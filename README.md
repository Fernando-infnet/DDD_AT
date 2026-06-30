# Music Streamer (minimal)

Projeto exemplo com Spring Boot, H2 e modelagem DDD para requisitos de streaming e antifraude.

Run:

```bash
mvn spring-boot:run
```

Endpoints principais (REST):
- POST /api/accounts -> criar usuário
- POST /api/accounts/{userId}/card -> anexar cartão
- POST /api/accounts/{userId}/subscription -> criar assinatura (aplica regra: 1 plano ativo)
- POST /api/transactions/{userId}/authorize -> autorizar transação (aplica regras antifraude)
- POST /api/playlists/{userId} -> criar playlist
- POST /api/playlists/{userId}/{playlistId}/tracks -> adicionar música
- POST /api/favorites/{userId} -> favoritar música

Regras antifraude implementadas em `AntiFraudService`:
- usuário deve possuir cartão
- cartão deve estar ativo
- max 3 transações em 2 minutos
- max 2 transações idênticas (valor+merchant) em 2 minutos
# DDD_AT
