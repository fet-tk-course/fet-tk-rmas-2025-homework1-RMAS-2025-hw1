

README.md 



STAVKA I -> Kratak opis strukture projekta i odnosa izmedju interfejsa i klasa.

Interface Osoba predstavlja 'ugovor' kojeg moraju ispostovati sve klase koje ga implementiraju. Odredjuje ponasanje (metode) koje ce imati svaka klasa koja ga implementira kao i klase koje nasljedjuju tu klasu. Svaka klasa koja ga implementira mora definisati svoje verzije ovih metoda. S obzirom na samu prirodu i definiciju interface, metode se samo deklarisu, ne i definisu, te se override-aju u klasama koje ga implementiraju. U sustini interface ne cuva nikakvo stanje. Prednost je sto jedna klasa moze implementirati vise interfacea. Omogucen je polimorfizam, kod je fleksibilniji i osigurana je mogucnost vise 'razlicitih Osoba' koje dijele zajednicko ponasanje.

Klasa Programer je apstraktna klasa koja implementira prvobitno definisani interface sto znaci da implementira sve deklarirane metode iz istog. S obzirom da se ne prave instance klase Programer direktno, ta klasa se proglasava apstraktnom i nasljedjuju je razliciti tipovi/klase, konkretno u ovom slucaju razliciti Developeri, odnosno Frontend i Backend Developer. Programer se moze smatrati generickim konceptom i u stvarnosti uglavnom postoje konkretne izvedbe pomenutog tipa te iz tog razloga direktne instance nije prakticne. Apstraktna klasa osigurava zajednicku logiku za sve podklase koje je naslijede.

Polja koja data klasa posjeduje su jasno specificirana u postavci zadatka. Jedna od stavki koja je ispostovana je sto vise val i immutable da se koristi, odnosno gdje god treba.

Parametar jezici namjerno nije oznacen kao val (ili var) s obzirom da se transformise u lowercase verziju koja osigurava za unos npr. Java, JAVA, jAVA i JAVa nisu cetiri programska jezika nego zapravo jedan. S obzirom da nije efikasno praviti dva property-ja, uzima se kao parametar u prvom slucaju i zivi samo dok zivi i izvrsenje tog dijela koda, ne ostaje kao clan objekta.

Osigurana je i validacija klasa, odnosno objekata, tj. da se isti ne kreiraju u slucaju nevalidnog unosa.

Obje klase BackendDeveloper i FrontendDeveloper nasljedjuju apstraktnu klasu Programer i prosiruju je je dodatnim property-jem specificnim za tu vrstu Developera.
Klasa BackendDeveloper dodaje property glavniBackendFramework te nasljedjuje sve property-je iz superklase, odnosno roditeljske klase.
Klasa FrontendDeveloper dodaje property glavniFrontendFramework te takodjer nasljedjuje sve property-je iz superklase, odnosno roditeljske klase.

Kada subklasa uzima parametre koji vec postoje kao clanovi superklase (ime, prezime, godine iskustva itd u nasem slucaju) isti se ne oznacavaju sa var/val s obzirom da bi to kreiralo nova polja/clanove u subklasi sto bi uzrokovalo u sustini dupliranje i konflikt. Umjesto toga parametri se prosljedjuju roditeljskom konstruktoru koji vec ima var/val oznaku i kreira potrebana polja. Subklasa ih automatsi nasljedjuje. 

Razlicite klase koje su nasljedile klasu Programer mogu se tretirati kao jedinstveni tip, odnosno npr. u kontejner/kolekciju koja sadrzi elemente tipa Programer mogu se dodavati sve klase koje su izvedene od te iste. U sustini, polimorfizam. Omoguceno je pozivanje zajednickih metoda na razlicitim objektima,  a u runtimeu se odlucuje koje konkretne implementacije koristiti. 




Stavka II - Objasnjenje kako pokrenuti program
Koristio sam Kotlin Playground.
Koraci: 
-Kopirati kompletan kod u editor.
-Kliknuti na dugme Run.
Rezultati ce biti prikazani u konzoli ispod koda.




Stavka III - Uporedna analizu dva pristupa (sa i bez funkcije za grupisanje)

1) Implementacija koja osigurava brojanje koliko programera koristi odredjeni programski jezik

Klasicni pristup je jasan i eksplicitno pokazuje sta se desava unutar koda. Pogodno je za lakse razumjevanje, ali donosi vise koda i vecu mogucnost greske. U sustini daje vecu kontrolu. Pristup koji koristi predefinisane funkcije donosi kraci i citljiviji kod i manje prostora za greske s obzirom da se koristi vec implementirana logika. Medjutim, moze biti manje razumljiv onima koji nisu upoznati sa 'gotovim' funkcijama.
Dakle, oba pristupa ustvari daju isti rezultat (sto je i najvaznije). 

2) Implementacija koja racuna prosjecno iskustvo po programskom jeziku

Klasicni pristup osigurava potpunu kontrolu nad proracunom (rucno azuiranje). Jasna logika sta se desava u svakom koraku (liniji koda). Nedostaci se svode na vise koda, manju citljivost, vecu vjerovatnocu za greske kao i potrebu za uvodjenjem i kreiranjem dodatnim kontejnera/kolekcija.
Pristup koji koristi predefinisane funkcije osigurava krace i citljivije rjesenje. Medjutim, samo rjesenje moze biti i kompleksno posebno za pocetnike ili prosjecne programere koji mozda i nisu ranije koristili ovakve ili slicne funkcije nego klasicni pristup.




Stavka IV - Upotreba AI alata (chatgpt) - Takodjer sam napisao i u kodu, ovdje cu samo ponoviti.

-Za validaciju podataka (copy-paste iz komentara iz koda ovdje u README dokument):
//S obzirom na zahtjev validacije podataka opcije koje su mi prvobitno pale na pamet (kako smo radili na nekim
//ranijim predmetima) su bile bacanje iznimke (nije spomenuto na RMAS-u pa se nisam odlucio za tu mogucnost),
//setovanje default vrijednosti za polja kao i
//provjera da li su npr. polja tipa string prazna, tipa int imaju negativne vrijednost i slicno te tek u tom slucaju
//setovanje istih na odabrane vrijednosti tipa "Anoniman" ili vrijednost 0 u slucaju negativne.
//Prilikom provjere ispravnosti koda koristeci AI (chatgpt) sugestija je bila koristiti require i metode
//isNotBlank i isNotEmpty.
//Odlucio sam se za isto s obzirom da u mojoj prethodnoj implementaciji polja su morala biti oznacena kao var, a ne kao val
//(sva polja) sto nije preporucljivo za raditi, a uostalom utice i na jednu od stavki koje treba ispostovati u zadaci, tj
//koristiti val gdje god je moguce. Require je jednostavnija funkcija tako da je i to bio razlog promjene init bloka koda
//Provjerava uslov unutar malih zagrada te ako se evaluira kao true onda program nastavlja normalno izvodjenje, a ako se
//evaluira kao false onda baca iznimku sa porukom i u sustini blokira kreiranje objekta

-Zadnja linija koda u funkciji koja racuna prosjek, te za ispravku greske u liniji u kojoj sam imao dvoznacnost za it.

-Savjete za restruktuiranje koda koji se brine o ispisu kako bi se dobio ljepsi i cisci kod 

-Savjet za koristit forEach za ispisivanje mape (kljuc-vrijednost), u smislu prakticnija opcija




Stavka V - Ispis u konzoli nakon pokretanja programa

Provjera funkcije za ispis sa po 5 kreiranih Frontend/Backend developera: 
Amar Alic - Backend Developer - jezici: c++, c - framework: django
Emir Ascic - Frontend Developer - jezici: python - framework: react
Amila Music - Backend Developer - jezici: python, c - framework: express
Edin Hodzic - Frontend Developer - jezici: php, c - framework: vue
Amila Hasic - Backend Developer - jezici: go, java - framework: express
Ernes Avdic - Frontend Developer - jezici: javascript - framework: react
Sejla Mujanovic - Backend Developer - jezici: kotlin - framework: django
Mirza Hadzic - Frontend Developer - jezici: javascript, typescript - framework: angular
Amina Music - Backend Developer - jezici: ruby, c++ - framework: django
Adin Hodzic - Frontend Developer - jezici: javascript, c - framework: vue

Prebrojavanje programskih jezika: 
Sa Kotlin funkcijama:
c++: 2 programera
c: 4 programera
python: 2 programera
php: 1 programera
go: 1 programera
java: 1 programera
javascript: 3 programera
kotlin: 1 programera
typescript: 1 programera
ruby: 1 programera
Rucno:
c++: 2 programera
c: 4 programera
python: 2 programera
php: 1 programera
go: 1 programera
java: 1 programera
javascript: 3 programera
kotlin: 1 programera
typescript: 1 programera
ruby: 1 programera

Prosjecno iskustvo po jeziku
Rucno:
c++: 5.0 godina
c: 6.0 godina
python: 3.0 godina
php: 12.0 godina
go: 11.0 godina
java: 11.0 godina
javascript: 3.3333333333333335 godina
kotlin: 2.0 godina
typescript: 6.0 godina
ruby: 5.0 godina
Sa Kotlin funkcijama:
c++: 5.0 godina
c: 6.0 godina
python: 3.0 godina
php: 12.0 godina
go: 11.0 godina
java: 11.0 godina
javascript: 3.3333333333333335 godina
kotlin: 2.0 godina
typescript: 6.0 godina
ruby: 5.0 godina

Osobe koje koriste react Framework su: 
Emir Ascic
Ernes Avdic

Tri 'check' provjere za main - Trebali bi dobiti potvrdne odgovore ukoliko je sve okej
Sve je ok
Oba pristupa za prebrojavanje daju isti rezultat
Uspjesna provjera



Stavka VI: kraca napomena - Sto se tice pravila za ujednaceno imenovanje varijabli i funkcija, dvoumio sam se izmedju opcije
kracih i jedonstavnijih imena ili duzih, ali sto deskriptivnijih. Odlucio sam se za drugu opciju iako mozda nije
toliko standardno imati takve slucajeve.