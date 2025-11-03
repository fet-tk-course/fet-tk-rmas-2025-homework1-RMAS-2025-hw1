

interface Osoba{
    fun puniIdentitetOsobe(): String
    fun dajOznakuZemljeBoravka(): String
}

abstract class Programer(
    val ime: String,
    val prezime: String,
    var brojGodinaIskustva: Int,
    val oznakaZemljeBoravka: String,
    jezici: List<String>  
): Osoba{
    val skupProgramskihJezikaKojeProgramerKoristi: List<String> =
        jezici.map{it.lowercase()}
   	override fun puniIdentitetOsobe(): String{
        return "$ime $prezime"  
    }
   	override fun dajOznakuZemljeBoravka(): String{
        return oznakaZemljeBoravka
    }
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
       init{
        require(ime.isNotBlank()){"Ime ne moze biti prazno"}
        require(prezime.isNotBlank()){"Prezime ne moze biti prazno"}
        require(brojGodinaIskustva>=0){"Broj godina iskustva ne moze biti negativan"}
        require(oznakaZemljeBoravka.isNotBlank()){"Oznaka zemlje ne moze biti prazna"}
        require(skupProgramskihJezikaKojeProgramerKoristi.isNotEmpty()){
            "Programer mora poznavati barem jedan jezik"}
    	}
    }

	class BackendDeveloper(
		ime: String,
		prezime: String,
		brojGodinaIskustva: Int,
    	oznakaZemljeBoravka: String,
		skupProgramskihJezikaKojeProgramerKoristi: List<String>,
		glavniBackendFrameworkPom: String
	): Programer(ime, prezime, brojGodinaIskustva, oznakaZemljeBoravka,
		skupProgramskihJezikaKojeProgramerKoristi){
    	val glavniBackendFramework: String=
		glavniBackendFrameworkPom.lowercase()
    	init{
        require(glavniBackendFramework.isNotBlank()){
            "Glavni Backend Framework mora biti poznat"
        }
	}
}
	class FrontendDeveloper(
		ime: String,
		prezime: String,
		brojGodinaIskustva: Int,
    	oznakaZemljeBoravka: String,
		skupProgramskihJezikaKojeProgramerKoristi: List<String>,
		glavniFrontendFrameworkPom: String
	): Programer(ime, prezime, brojGodinaIskustva, oznakaZemljeBoravka,
		skupProgramskihJezikaKojeProgramerKoristi){
        val glavniFrontendFramework: String=
		glavniFrontendFrameworkPom.lowercase()
    	init{
        require(glavniFrontendFramework.isNotBlank()){
            "Glavni Frontend Framework mora biti poznat"
        }
	}
}
	fun kolikoProgrameraKoristiOdredjeniProgramskiJezik(programeri: List<Programer>) : Map<String, Int>{
    	val mapa=mutableMapOf<String, Int>()
		for(programer in programeri){
        	for(programskiJezik in programer.skupProgramskihJezikaKojeProgramerKoristi){
            	mapa[programskiJezik]=(mapa[programskiJezik]?:0)+1
        }
    }
		return mapa
}

	fun kolikoProgrameraKoristiOdredjeniProgramskiJezikSaKotlinFunkcijama(programeri: List<Programer>) : Map<String, Int>{
		return programeri
        .map{it.skupProgramskihJezikaKojeProgramerKoristi}
		.flatten()
        .groupingBy{it}
        .eachCount()
	}

	fun prosjecnoRadnoIskustvoUGodinama(programeri: List<Programer>): Map<String, Double>{
    val mapaSaKljucemJezikVrijednoscuProsjek=mutableMapOf<String, Double>()
	val mapa=mutableMapOf<String,Pair<Int, Int>>()
		for(programer in programeri){
        	for(programskiJezik in programer.skupProgramskihJezikaKojeProgramerKoristi){
            val temp=mapa[programskiJezik]?: Pair(0,0)
			val suma=temp.first+programer.brojGodinaIskustva
            val broj=temp.second+1
            mapa[programskiJezik]=Pair(suma,broj)
			mapaSaKljucemJezikVrijednoscuProsjek[programskiJezik]=suma.toDouble()/broj
        }
    }
    return mapaSaKljucemJezikVrijednoscuProsjek
}

	fun prosjecnoRadnoIskustvoUGodinamaSaGroupBy(programeri: List<Programer>): Map<String, Double>{
    	return programeri
        .flatMap{p->p.skupProgramskihJezikaKojeProgramerKoristi.map{it to p.brojGodinaIskustva}}
        .groupBy({it.first}, {it.second})
        .mapValues{it.value.average()}   //ai (chatgpt) prijedlog za koristenje flatMap umjesto
										 //flatten+map kao i za zadnju liniju koda. 
											//+ chatgpt ispravka jer sam u oba lambda izraza
											//unutar bloka flatMap koristio it, odnosno imao
                                            //dvoznacnost
}

fun filtrirajPoFrameworku(programeri: List<Programer>, framework: String): List<Programer>{
    val rezultat=mutableListOf<Programer>()
    val frameworkMalaSlova=framework.lowercase()
    for(programer in programeri){
        if(programer is BackendDeveloper && programer.glavniBackendFramework==frameworkMalaSlova){
            rezultat.add(programer)
        }
        else if (programer is FrontendDeveloper && programer.glavniFrontendFramework==frameworkMalaSlova){
            rezultat.add(programer)
        }
    }
    return rezultat
}

 fun ispisInformacijaOProgrameru(programer: Programer){
    print("${programer.ime} ${programer.prezime} - ")
    if(programer is BackendDeveloper){
        print("Backend Developer - ")
        print("jezici: ${programer.skupProgramskihJezikaKojeProgramerKoristi.joinToString(", ")} - ")
        print("framework: ${programer.glavniBackendFramework}")
    } else if(programer is FrontendDeveloper){
        print("Frontend Developer - ")
        print("jezici: ${programer.skupProgramskihJezikaKojeProgramerKoristi.joinToString(", ")} - ")
        print("framework: ${programer.glavniFrontendFramework}")
    }
 	    println()
}
  //iako sam osigurao ispravan ispis ranije, poslusao sam chat gpt prijedlog i napisao ljepsi kod
  //za ovu funkciju, rezultat je ostao isti u konacnici ali je kod znatno pregledniji nego
  //sto je bio u prvoj verziji
  
  //isti savjet sam uvazio i za main funkciju gdje je trebao ispisati mapu koju smo dobili pozivom
  //odgovarajucih funkcija -> ispis koristeci forEach
 
    fun main(){
 
    val osoba1=BackendDeveloper("Amar", "Alic", 5, "BA",
                                    listOf("c++", "c"), "django")
   
    val osoba2=FrontendDeveloper("Emir", "Ascic", 2, "BA",
                                      listOf("python"), "react")
   
	val osoba3=BackendDeveloper("Amila", "Music", 4, "BA",
                                    listOf("python", "c"), "express")
   
    val osoba4=FrontendDeveloper("Edin", "Hodzic", 12, "BA",
                                      listOf("php", "c"), "vue")
    val osoba5=BackendDeveloper("Amila", "Hasić", 11, "BA",
                                    listOf("go","java"), "express")
   
    val osoba6=FrontendDeveloper("Ernes", "Avdic", 1, "BA",
                                      listOf("javascript"), "react")
    val osoba7=BackendDeveloper("Sejla", "Mujanovic", 2, "BA",
                                    listOf("kotlin"), "django")
   
    val osoba8=FrontendDeveloper("Mirza", "Hadzic", 6, "BA",
                                      listOf("javascript", "typescript"), "angular")
    val osoba9=BackendDeveloper("Amina", "Music", 5, "BA",
                                    listOf("ruby","c++"), "django")
   
    val osoba10=FrontendDeveloper("Adin", "Hodzic", 3, "BA",
                                      listOf("javascript","c"), "vue")
   
    println("Provjera funkcije za ispis sa po 5 kreiranih Frontend/Backend developera: ")
    ispisInformacijaOProgrameru(osoba1)
    ispisInformacijaOProgrameru(osoba2)
    ispisInformacijaOProgrameru(osoba3)
    ispisInformacijaOProgrameru(osoba4)
    ispisInformacijaOProgrameru(osoba5)
    ispisInformacijaOProgrameru(osoba6)
    ispisInformacijaOProgrameru(osoba7)
    ispisInformacijaOProgrameru(osoba8)
    ispisInformacijaOProgrameru(osoba9)
    ispisInformacijaOProgrameru(osoba10)
   	
	println()
    println("Prebrojavanje programskih jezika: ")

	val sviProgrameri=listOf(osoba1, osoba2, osoba3, osoba4, osoba5, osoba6,
                        osoba7, osoba8, osoba9, osoba10)


	println("Sa Kotlin funkcijama:")
	val mapaJezika1=kolikoProgrameraKoristiOdredjeniProgramskiJezikSaKotlinFunkcijama(sviProgrameri)
	mapaJezika1.forEach{(jezik, broj)->
    println("$jezik: $broj programera")
	}


	println("Rucno:")
	val mapaJezika2=kolikoProgrameraKoristiOdredjeniProgramskiJezik(sviProgrameri)
	mapaJezika2.forEach{(jezik, broj)->
    println("$jezik: $broj programera")
	}

	println()
	println("Prosjecno iskustvo po jeziku")
	println("Rucno:")
	val prosjecnoIskustvo1=prosjecnoRadnoIskustvoUGodinama(sviProgrameri)
	prosjecnoIskustvo1.forEach{(jezik, prosjek)->
    println("$jezik: $prosjek godina")
	}

	println("Sa Kotlin funkcijama:")
	val prosjecnoIskustvo2=prosjecnoRadnoIskustvoUGodinamaSaGroupBy(sviProgrameri)
	prosjecnoIskustvo2.forEach{(jezik, prosjek)->
    println("$jezik: $prosjek godina")
	}
	
    println()
    
	println("Osobe koje koriste react Framework su: ")
    val filtriranjePoFrameworku=filtrirajPoFrameworku(sviProgrameri,"react")
    for(programer in filtriranjePoFrameworku){
    when(programer){
        is BackendDeveloper->println("${programer.puniIdentitetOsobe()}")
        is FrontendDeveloper->println("${programer.puniIdentitetOsobe()}")
        else->println("Nepoznat tip programera")
    }
}
    println()    	
   	println("Tri 'check' provjere za main - Trebali bi dobiti potvrdne odgovore ukoliko je sve okej")    
	
	if(mapaJezika1["javascript"]==3){
    	println("Sve je ok")
	} else{
    	println("Greska: JavaScript nema 3 programera")
	}

	if (mapaJezika1==mapaJezika2){
    	println("Oba pristupa za prebrojavanje daju isti rezultat")
	} else{
    	println("Pristupi daju razlicite rezultate!")
	}
   
	if(mapaJezika1["javascript"]==mapaJezika2["javascript"]){
    	println("Uspjesna provjera")
	} else{
    	println("Nesto nije okej")
	}
    
    
}