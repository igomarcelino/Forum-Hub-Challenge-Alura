package io.github.challenge_forum_hub.service;


import io.github.challenge_forum_hub.model.usuario.DadosUsuarioLogado;
import io.github.challenge_forum_hub.model.usuario.UsuarioRepository;
import io.github.challenge_forum_hub.model.usuario.dto.UsuarioRequestLoginDTO;
import org.apache.coyote.BadRequestException;
import org.apache.coyote.Response;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.oauth2.jwt.JwtClaimsSet;
import org.springframework.security.oauth2.jwt.JwtEncoder;
import org.springframework.security.oauth2.jwt.JwtEncoderParameters;
import org.springframework.stereotype.Service;

import java.time.Instant;

@Service
public class AutenticacaoService {

    private final JwtEncoder jwtEncoder;
    private final BCryptPasswordEncoder cryptPasswordEncoder;
    private final UsuarioRepository usuarioRepository;

    public AutenticacaoService(JwtEncoder jwtEncoder, BCryptPasswordEncoder cryptPasswordEncoder, UsuarioRepository usuarioRepository) {
        this.jwtEncoder = jwtEncoder;
        this.cryptPasswordEncoder = cryptPasswordEncoder;
        this.usuarioRepository = usuarioRepository;
    }

    public DadosUsuarioLogado login(UsuarioRequestLoginDTO dto){

        var usuario = usuarioRepository.findByEmail(dto.email());

        if (usuario.isEmpty() || usuario.get().isLoginCorrect(dto,cryptPasswordEncoder)){
            throw new BadCredentialsException("Usuario ou senha invalidos");
        }

        var scope = usuario.get().getRoles();

        var claims = JwtClaimsSet.builder()
                .issuer("api-forum-hub")
                .subject(usuario.get().getId_usuario().toString())
                .expiresAt(Instant.now().plusSeconds(3000L))
                .claim("scope", scope)
                .issuedAt(Instant.now())
                .build();

        var jwtValue = jwtEncoder.encode(JwtEncoderParameters.from(claims)).getTokenValue();

        return new DadosUsuarioLogado(jwtValue,3000L);
    }
}
