# Music Streamer

Projeto exemplo com Spring Boot, H2 e modelagem DDD para streaming e antifraude.

Run:

```bash
mvn spring-boot:run
```

Regras antifraude implementadas em `AntiFraudService`:
- usuário deve possuir cartão
- cartão deve estar ativo
- max 3 transações em 2 minutos
- max 2 transações idênticas (valor+merchant) em 2 minutos

Endpoints principais (REST):
- POST /api/accounts -> criar usuário
  ```bash
  curl -X POST http://localhost:8080/api/accounts \
    -H "Content-Type: application/json" \
    -d '{"name":"Pedro"}'
  ```

<img width="706" height="356" alt="image" src="https://github.com/user-attachments/assets/00bdc5f0-2c0e-4832-a39f-3116c0a96502" />
  
- POST /api/accounts/{userId}/card -> anexar cartão
  ```bash
  curl -X POST http://localhost:8080/api/accounts/USER_ID/card \
    -H "Content-Type: application/json" \
    -d '{"number":"1111111111111111","expiry":"2027-12-31"}'
  ```

<img width="706" height="375" alt="image" src="https://github.com/user-attachments/assets/fd4fd8db-4a86-45ce-88cc-7adada13770a" />

- POST /api/accounts/{userId}/subscription -> criar assinatura (aplica regra: 1 plano ativo)
  ```bash
  curl -X POST http://localhost:8080/api/accounts/USER_ID/subscription \
    -H "Content-Type: application/json" \
    -d '{"plan":"monthly"}'
  ```

<img width="705" height="397" alt="image" src="https://github.com/user-attachments/assets/7c255e5a-1a98-474a-a3d1-73a170e19a2d" />

*Tentando um plano com um usuário que já possui*
<img width="702" height="316" alt="image" src="https://github.com/user-attachments/assets/28053683-26c6-4a4a-a215-0a880cf94cb7" />

- POST /api/transactions/{userId}/authorize -> autorizar transação (aplica regras antifraude)
  ```bash
  curl -X POST http://localhost:8080/api/transactions/USER_ID/authorize \
    -H "Content-Type: application/json" \
    -d '{"amount":29.90,"merchant":"Spotify"}'
  ```

<img width="705" height="409" alt="image" src="https://github.com/user-attachments/assets/5b3c8581-dfa3-4768-8d26-a423aaf5e25a" />

- POST /api/playlists/{userId} -> criar playlist
  ```bash
  curl -X POST http://localhost:8080/api/playlists/USER_ID \
    -H "Content-Type: application/json" \
    -d '{"name":"Favoritas Rock"}'
  ```

<img width="700" height="414" alt="image" src="https://github.com/user-attachments/assets/ec0d33be-8758-4987-8db6-d33ed0b9ac19" />
  
- POST /api/playlists/{userId}/{playlistId}/tracks -> adicionar música
  ```bash
  curl -X POST http://localhost:8080/api/playlists/USER_ID/PLAYLIST_ID/tracks \
    -H "Content-Type: application/json" \
    -d '{"trackId":"22"}'
  ```

<img width="700" height="528" alt="image" src="https://github.com/user-attachments/assets/a1976948-8ac2-4c90-b80e-997db57519ba" />
  
- POST /api/favorites/{userId} -> favoritar música
  ```bash
  curl -X POST http://localhost:8080/api/favorites/USER_ID \
    -H "Content-Type: application/json" \
    -d '{"trackId":"22"}'
  ```

<img width="700" height="352" alt="image" src="https://github.com/user-attachments/assets/e92c9bbb-fdff-462d-bcc4-b7b806ecbb63" />
