package com.rahul.customerengine.app

import com.rahul.customerengine.model.Customer

object Main extends App {

  val customer = Customer(
    id = 1,
    name = "Rahul",
    email = "rahul@test.com",
    age = 30,
    city = "Bangalore",
    isPremium = true
  )

  println(customer)
}
