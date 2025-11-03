interface Person {
    val name: String
    val surname: String
    val jobTitle: String
    
    fun getIdentity(){println("Ime i prezime: $name $surname")}
    fun getJobTitle(){println ("Profesionalna titula: $jobTitle")}
}

open class Engineer(
    override val name: String, 
    override val surname: String, 
    override val jobTitle: String,
    var yearsOfExp: Int,
    var expertise: MutableList<String>
) : Person{
     init{
         require(name.isNotBlank() && surname.isNotBlank()){
             "Niste unijeli ime i prezime!"
         }
         require(yearsOfExp >= 0){
             "Unijeli ste negativan broj godina!"
         }
         require(expertise.size > 0){
             "Niste unijeli ni jednu ekspertizu!"
         }
     }
}

class SoftwerEng(
    name: String,
    surname: String,
    jobTitle: String,
    yearsOfExp: Int,
    expertise: MutableList<String>,
    var numOfProjects: Int
) : Engineer(name, surname, jobTitle, yearsOfExp, expertise) {
    fun getNumProjects() : Int {return numOfProjects}
}

class ElectricalEng(
    name: String,
    surname: String,
    jobTitle: String,
    yearsOfExp: Int,
    expertise: MutableList<String>,
    var numOfCertificates: Int
) : Engineer(name, surname, jobTitle, yearsOfExp, expertise) {
    fun getNumCertificates() : Int {return numOfCertificates}
}

fun group(engineers: List<Engineer>) : MutableMap<String, MutableList<Engineer>> {
    var grouped = engineers.fold(mutableMapOf<String, MutableList<Engineer>>()){mapInstance, engineer -> 
    engineer.expertise.forEach { exper ->
        
        val listOfEngineers = mapInstance.getOrPut(exper, {mutableListOf()})
   	    if(engineer.yearsOfExp >= 5){    
        listOfEngineers.add(engineer)
        }
    }
    mapInstance
    }
    return grouped
}

fun mostExpirienced(engineers: List<Engineer>) : Engineer {
	val mostExp = engineers.reduce{expEngineer, nextEngineer -> 
    if(expEngineer.yearsOfExp > nextEngineer.yearsOfExp){
    	expEngineer
    }else{
        nextEngineer
    }
    }    
    return mostExp
}

fun totalNum(engineers: List<Engineer>) : Int{
    val totalMap = engineers
        .groupingBy { 
            when(it) {
                is SoftwerEng -> "Softver"
                is ElectricalEng -> "Elektro"
                else -> "Ostali" 
            }
        }
        .aggregate{key, acc: Int?, engineer, first -> 
        	val total = acc ?: 0
        	when(engineer){
            	is SoftwerEng -> total + engineer.numOfProjects
            	is ElectricalEng -> total + engineer.numOfCertificates
                else -> total
        }
    }
    return totalMap.values.sum()
}

fun printDetails(engineers: List<Engineer>) {
        
    engineers.forEach { engineer ->
        
        val name = engineer.name
        val experience = engineer.yearsOfExp
        val expertiseStr = engineer.expertise.joinToString(", ")
		val jobTitle = engineer.jobTitle
        
        val specificData = when (engineer) {
            
            is SoftwerEng -> {
                val data = "Projekti: ${engineer.numOfProjects}"
                data
            }
            
            is ElectricalEng -> {
                val data = "Certifikati: ${engineer.numOfCertificates}"
                data
            }
            else -> {}
        }
        println("$name – $jobTitle – $experience – ekspertize: [$expertiseStr] – $specificData")
    }
}

fun main() {
	
    val ing1 = ElectricalEng("Adnan","Hasic", "Inzenjer elektrotehnike", 8, mutableListOf("Kotlin", "PHP", "Python", "C++"),4)
    val ing2 = SoftwerEng("Azmin","Hasic", "Softver inzenjer", 9, mutableListOf("C", "C#", "Java", "C++"),4)
    val ing3 = ElectricalEng("Armin","Coralic", "Inzenjer elektrotehnike", 7, mutableListOf("JavaScript", "Java", "Python", "C++"),6)
    val ing4 = SoftwerEng("Dzenan","Cerkezovic", "Softver inzenjer", 2, mutableListOf("Kotlin", "PHP", "C", "C++"),8)
    
    val ing = listOf<Engineer>(ing1, ing2, ing3, ing4)
    
    val grouped = group(ing)
    val mostExp = mostExpirienced(ing)
    val totalNumber = totalNum(ing)
    println("Raspored inzenjera po ekspertizama: ")
    for(engineer in grouped) {
        val namesOfEng = engineer.value.map { it.name }.joinToString(", ")
        println("${engineer.key} = $namesOfEng")
    }
    println("Najiskusniji inzenjer: ${mostExp.name} \n")
    println("Ukupan broj projekata i certifikata: $totalNumber \n")
    println("Ispis detalja o inzenjerima:")
    printDetails(ing)
    
}


