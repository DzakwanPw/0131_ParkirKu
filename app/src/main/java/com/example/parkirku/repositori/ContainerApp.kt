package com.example.parkirku.repositori

interface ContainerApp {
    val repositoriParkir: RepositoriParkir
}

class ContainerDataApp : ContainerApp {
    override val repositoriParkir: RepositoriParkir by lazy { RepositoriParkirSementara() }
}