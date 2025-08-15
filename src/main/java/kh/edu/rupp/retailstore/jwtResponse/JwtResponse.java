package kh.edu.rupp.retailstore.jwtResponse;

import lombok.Builder;

import java.util.List;

@Builder
public record JwtResponse(
        String accessToken,
        String refreshToken
) {
}
