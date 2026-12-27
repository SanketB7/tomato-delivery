
package com.tomato.delivery.service;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.tomato.delivery.dto.ActorResponse;
import com.tomato.delivery.dto.EvalActorsRequest;
import com.tomato.delivery.dto.EvalActorsResponse;
import com.tomato.delivery.entity.Role;
import com.tomato.delivery.entity.User;
import com.tomato.delivery.entity.RiderProfile;
import com.tomato.delivery.repository.UserRepository;
import com.tomato.delivery.security.JwtService;
import com.tomato.delivery.repository.RiderProfileRepository;

@Service
public class EvalActorService {

    private final UserRepository userRepository;
    private final RiderProfileRepository riderProfileRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;

    public EvalActorService(
            UserRepository userRepository,
            RiderProfileRepository riderProfileRepository,
            PasswordEncoder passwordEncoder,
            JwtService jwtService) {

        this.userRepository = userRepository;
        this.riderProfileRepository = riderProfileRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtService = jwtService;
    }

    @Transactional
    public EvalActorsResponse createActors(EvalActorsRequest request) {

        List<ActorResponse> riders = new ArrayList<>();
        List<ActorResponse> restaurants = new ArrayList<>();
        List<ActorResponse> customers = new ArrayList<>();

        for (int i = 1; i <= request.getRiders(); i++) {
            User user = createUser("Eval Rider " + i, Role.RIDER);

            RiderProfile profile = new RiderProfile(
                    user,
                    request.getNear().getLat(),
                    request.getNear().getLng(),
                    request.getRider_capacity()
            );

            riderProfileRepository.save(profile);

            String token = jwtService.generateToken(
                    user.getEmail(), user.getRole().name());

            riders.add(new ActorResponse(
                    user.getId(), token, "RIDER", profile.getCapacity()));
        }

        for (int i = 1; i <= request.getRestaurants(); i++) {
            User user = createUser("Eval Restaurant " + i, Role.RESTAURANT);

            String token = jwtService.generateToken(
                    user.getEmail(), user.getRole().name());

            restaurants.add(new ActorResponse(
                    user.getId(), token, "RESTAURANT", null));
        }

        for (int i = 1; i <= request.getCustomers(); i++) {
            User user = createUser("Eval Customer " + i, Role.CUSTOMER);

            String token = jwtService.generateToken(
                    user.getEmail(), user.getRole().name());

            customers.add(new ActorResponse(
                    user.getId(), token, "CUSTOMER", null));
        }

        return new EvalActorsResponse(riders, restaurants, customers);
    }

    private User createUser(String name, Role role) {

        User user = new User();

        user.setName(name);
        user.setEmail("eval-" + UUID.randomUUID() + "@tomato.test");
        user.setPassword(passwordEncoder.encode(UUID.randomUUID().toString()));
        user.setRole(role);

        return userRepository.save(user);
    }
}
