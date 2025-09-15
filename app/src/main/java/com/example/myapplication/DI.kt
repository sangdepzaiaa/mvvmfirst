package com.example.myapplication

interface todo{
    fun getString():String
}

class getService: todo{
    override fun getString(): String {
        return "get String"
    }
}

class getProfile: todo{
    override fun getString(): String {
        return  " get Profile"
    }
}

class Service(val repo: todo){
    fun getS() = repo.getString()
}

class Profile(val repo: todo){
    fun getP() = repo.getString()
}

fun main(){
    val repo:todo = getService()

    val a = Service(repo)
    val b = Profile(repo)

    println(a.getS())
    println(b.getP())

    val repo2:todo = getProfile()

    val x = Service(repo2)
    val y = Profile(repo2)

    println(x.getS())
    println(y.getP())

}