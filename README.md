# Praxis Description

The is a short description of the syntax of the Praxis language.
Praxis is a coding language make using Java in the first implementation
and C in the second implementation.

The keywords in Praxis are based in High Valyrian. Indeed, the language is an
experiment to see how a language for HV speakers would be. And additionally, it
is hoped that this interpreted language will be the first pick for people seeking to code 
using the HV language.


## Data Types:

boolean (dreje, pirta)

numbers (123)

strings ("words")

nil  (daorun)

@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@

## Operators:
=

'+'

'-'

'*'

/

%

## comparison:
<

<=

>

'>='

==

!=

## logical:
!

se

ia

@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@
## precedence and grouping:
broz verdon = (verd1 + verd2)/2; 

//

var average = (min + max) / 2;

broz ( is like var, used to declare as variable)

## Statements:
arris "rytsas vys";  

//

print "Hello, world!";

## Control Flow:

lo (mirros){

    arris "issa";

} lodaor{

    arris "daor";

}

//
if (condition) {

  print "yes";

} else {

  print "no";

}

broz a = 1;

harri (a < 10){

  arris a;

  a = a +1;

}

//

var a = 1;

while (a < 10) {

  print a;

  a = a + 1;

}



jedo (broz a=1; a<10; a =a +1){

   arris a:

}

//

for (var a = 1; a < 10; a = a + 1) {

  print a;

}

@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@
## Functions:
gaomon irughasUnyarys(a,b){

    irughas a + b;

}

//

fun returnSum(a, b) {

  return a + b;

}


@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@
## Classes:
Lus Kisalbar{

   keras(){

	arris "Parklon keraks";

   }

   tegivot(sparos){

	arris "Syri ipradas, "+sparos+".";

   }

}

//

class Breakfast {

  cook() {

    print "Eggs a-fryin'!";

  }


  serve(who) {

    print "Enjoy your breakfast, " + who + ".";

  }

}



broz kis = Kisalbar();

arris kis;

//

var breakfast = Breakfast();

print breakfast;


