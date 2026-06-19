package com.user.domain.usecase;

import com.user.domain.api.IUserServicePort;
import com.user.domain.helper.constants.DomainConstants;
import com.user.domain.helper.exceptions.DateConflictException;
import com.user.domain.helper.exceptions.DuplicateBootcampsException;
import com.user.domain.model.Bootcamp;
import com.user.domain.model.User;
import com.user.domain.spi.IUserPersistencePort;
import lombok.RequiredArgsConstructor;
import reactor.core.publisher.Mono;

import java.time.LocalDateTime;
import java.util.List;

@RequiredArgsConstructor
public class UserUseCase implements IUserServicePort {

    private final IUserPersistencePort userPersistencePort;

    @Override
    public Mono<String> registerBootcamps(List<Bootcamp> bootcamps, String email) {
        return userPersistencePort.findByEmail(email)
                .flatMap(user -> this.checkDuplicateBootcamps(bootcamps, user))
                .flatMap(user -> this.checkDates(bootcamps, user))
                .flatMap(user -> {
                    user.getRegisteredBootcamps().addAll(bootcamps);
                    return userPersistencePort.save(user);
                })
                .map(User::getEmail);
    }

    private Mono<User> checkDuplicateBootcamps(List<Bootcamp> newBootcamps, User user) {
        List<Long> registeredBootcamps = user.getRegisteredBootcamps().stream()
                .map(Bootcamp::getId)
                .toList();

        List<Long> duplicateBootcamps = newBootcamps.stream()
                .map(Bootcamp::getId)
                .filter(registeredBootcamps::contains)
                .toList();

        if (!duplicateBootcamps.isEmpty()) {
            return Mono.error(new DuplicateBootcampsException(
                    DomainConstants.DUPLICATE_BOOTCAMP_MESSAGE, duplicateBootcamps));
        }

        return Mono.just(user);
    }

    private Mono<User> checkDates(List<Bootcamp> newBootcamps, User user) {
        List<Bootcamp> registeredBootcamps = user.getRegisteredBootcamps();
        for (Bootcamp newBootcamp : newBootcamps) {
            for (Bootcamp registeredBootcamp : registeredBootcamps) {
                if (this.overlap(newBootcamp, registeredBootcamp)) {
                    return Mono.error(new DateConflictException(List.of(newBootcamp.getId(), registeredBootcamp.getId())));
                }
            }
        }

        return Mono.just(user);
    }

    private boolean overlap(Bootcamp bootcamp1, Bootcamp bootcamp2) {
        LocalDateTime endDate1 = bootcamp1.getReleaseDate().plusDays(bootcamp1.getDurationDays());
        LocalDateTime endDate2 = bootcamp2.getReleaseDate().plusDays(bootcamp2.getDurationDays());
        return endDate1.isAfter(bootcamp2.getReleaseDate()) && endDate2.isAfter(bootcamp1.getReleaseDate());
    }
}
