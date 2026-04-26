# RastiApp

Yksinkertainen tehtävälista-sovellus Jetpack Composella.

### Mitä sovellus tekee:
- Näyttää listan tehtävistä
- Voit lisätä uusia tehtäviä
- Voit merkitä tehtäviä tehdyiksi (checkbox)
- Hakee yhden esimerkkitehtävän netistä (JSONPlaceholder API)

### Käytetyt tekniikat:
- **Jetpack Compose** – moderni käyttöliittymä
- **ViewModel** – hallitsee tehtävälistaa
- **mutableStateOf** – automaattinen käyttöliittymän päivitys
- Yksi HTTP GET -kutsu taustalla

### API-kutsu:
Käytetään mock-API:a: `https://jsonplaceholder.typicode.com/todos/1`