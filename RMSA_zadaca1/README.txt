Interface: Person
Djeluje kao ugovor ili specifikacija. Ono definira koje karakteristike svaka klasa mora imati.

Klase koje implementiraju Person moraju osigurati implementaciju za name, surname i jobTitle. Metode getIdentity i getJobTitle već imaju zadanu implementaciju, tako da klase koje ga implementiraju automatski "nasljeđuju" tu funkcionalnost.

Osnovna klasa: open class Engineer
Ona pruža konkretnu implementaciju za Person i dodaje nove funkcionalnosti specifične za inženjere. 

Koristi override val za name, surname i jobTitle kako bi zadovoljila ugovor interface-a Person. Ove vrijednosti prima kroz svoj konstruktor.

Dodaje dva nova svojstva koja Person nema: yearsOfExp (godine iskustva) i expertise (lista specijalnosti).

Logika inicijalizacije (init blok):

Ovaj blok se izvršava čim se kreira instanca klase Engineer.

Koristi se za validaciju podataka. Provjerava jesu li ime i prezime uneseni, jesu li godine iskustva nenegativan broj i je li unesena barem jedna ekspertiza. Ako bilo koji od ovih uvjeta nije zadovoljen, program će se prekinuti s greškom (bacit će IllegalArgumentException).

Klase: SoftwerEng i ElectricalEng
Ovo su specifične implementacije Engineer. One nasljeđuju sve od Engineer (a time i od Person) i dodaju svoje jedinstvene karakteristike.

SoftwerEng nasljeđuje Engineer. ElectricalEng nasljeđuje Engineer. SoftwerEng je Engineer. Budući da Engineer je Person, onda i SoftwerEng je Person. Isto vrijedi i za ElectricalEng.

SoftwerEng dodaje specifično svojstvo numOfProjects (broj projekata) i metodu getNumProjects() za dohvaćanje tog broja.
ElectricalEng dodaje specifično svojstvo numOfCertificates (broj certifikata) i metodu getNumCertificates() za dohvaćanje tog broja.

Budući da ove klase nemaju oznaku open, one su finalne (zatvorene) po defaultu. To znači da nijedna druga klasa ne može naslijediti SoftwerEng ili ElectricalEng. One su kraj hijerarhije.

Razlika između funkcija fold, reduce i aggregate

Funkcije fold, reduce i aggregate su funkcije koje nam služe za agregaciju, odn. svođenje kolekcija na jednu vrijednost.

Fold

Fold je funkcija koja kreće od neke eksplicitno definisane početne vrijednost. Tu vrijednost unosimo kao prvi argument, a kao drugi
argument unosim prvi element kolekcije. Prednost ove funkcije je što je bezbijedan ukoliko imamo praznu kolekciju zato što smo naveli
početnu vrijednost. 

Reduce

Reduce funkcija nema eksplicitnu početnu vrijednost, već kao početni argument koristi prvi element kolekcije, a operacija kreće od 
drugog elementa. Nedostatak je ukoliko imamo praznu kolekciju gdje će reduce baciti iznimku, jer on nema elementa kojeg će koristiti
kao početni.

Aggregate

Aggregate funkcija nam je pogodna ukoliko želimo da definišemo način na koji će se vršiti agregacija. Lambda funkcija prima čak četiri
argumenta: ključ grupe, trenutna vrijednost akumulatora, trenutni element, boolean koji kaže da li je to prvi element u grupi.

Korištenje AI alata

AI alati su korišteni kao pomoć u implementaciji agregacijskih funkcija fold, reduce i aggregate