## Mitä Room tekee

Room on Androidin työkalu, joka helpottaa tietokannan käyttöä. Sen avulla ei tarvitse kirjoittaa kaikkea SQLite-koodia käsin. Roomissa määritellään ensin Entity, joka on kuin mallipohja yhdelle tietueelle (esim. tehtävä). DAO sisältää CRUD-operaatiot. Repository hoitaa datan välittämisen ViewModelille, ja ViewModel puolestaan pitää huolta UI:sta. Näin data liikkuu turvallisesti ja UI päivittyy automaattisesti.
## Projektin rakenne

- **TaskEntity**: kuvaa yksittäistä tietokannan taulun riviä
- **TaskDAO**: määrittelee kaikki tietokantaoperaatiot kuten insert, update, delete ja query  
- **AppDatabase**: yhdistää Entityt ja DAO:t yhdeksi tietokantayksiköksi
- **TaskRepository**: toimii välikerroksena ViewModelin ja DAO:n välillä
- **TaskViewModel**: pitää kirjaa tehtävistä ja hallitsee UI:n tilaa
- **UI**: näyttää tehtävät käyttäjälle, ja käyttäjän toiminnot (lisää, muokkaa, poista) ohjataan ViewModelin kautta

## Datavirta

1. Käyttäjä tekee jotain UI:ssa (esim. lisää tai muokkaa tehtävää)  
2. UI kutsuu **ViewModelin** funktiota (esim. `addTask` tai `openTask`)  
3. **ViewModel** välittää datan **Repositorylle**  
4. **Repository** suorittaa Roomin **DAO**-operaation tietokannassa  
5. Muutokset tallentuvat **Entityihin** tietokannassa  
6. **Flow / StateFlow** palauttaa päivitetyn listan takaisin **ViewModeliin**  
7. UI kuuntelee Flow:ta ja päivittyy automaattisesti näkyviin muutokset  


Tämä rakenne varmistaa, että UI ei koskaan käsittele tietokantaa suoraan, vaan kaikki CRUD-operaatiot kulkevat hallitusti ViewModelin ja Repositoryn kautta.

Linkki videoon: https://youtu.be/TvB06F2LOA0
