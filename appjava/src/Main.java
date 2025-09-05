public class Main {
    public static void main(String[] args) {
        User user = new User("Nicolás");

        User user2 = new User("Felipe");


        user.saludar();
        user2.saludar();

        System.out.println(User.tableName);
    }

}


/*

public class Main {
    public static void main(String[] args) {
        User user = new User("Nicolás");

        User user2 = new User("Felipe");


        user.saludar();
        user2.saludar();

    }

}

*/


/*

public class Main {
    public static void main(String[] args) {
        User user = new User();
        user.name = "Nicolás";

        User user2 = new User();
        user2.name = "Felipe";

        user.saludar();
        user2.saludar();

    }

}

*/


/*

public class Main {
    public static void main(String[] args) {
        User user = new User();
        user.name = "Nicolás";

        User user2 = new User();
        user2.name = "Felipe";

        System.out.println(user.id);
        System.out.println(user2.id);

    }

}

*/


/*

public class Main {
    public static void main(String[] args) {
        User user = new User();
        user.name = "Nicolás";

        User user2 = new User();
        user2.name = "Felipe";

        System.out.println(user.name);
        System.out.println(user2.name);

    }

}

*/


/*

public class Main {
    public static void main(String[] args) {
        User user = new User();

    }

}

*/



/*

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String input = "";

        terminal : while (true) {

            mostrarOpciones();

            input = scanner.next().toLowerCase();

            switch (input) {
                case "1" :
                    int resultado = calculadora(scanner);
                    System.out.println("El resultado es: ");
                    System.out.println(resultado);
                    break;
                case "2" :
                    hackearNasa();
                    break;
                case "3" :
                    System.out.println("Chao mundo");
                    break terminal;
                default:
                    System.out.println("Comando inválido");
                    break;
            }

        }


    }

    static  void  mostrarOpciones() {
        System.out.println("Ingresa opción: ");
        System.out.println("1. Calculadora");
        System.out.println("2. Hackear la nasa");
        System.out.println("3. Salir");


    }


    static int calculadora(Scanner scanner) {
        System.out.println("Ingrese un número: ");
        int a = scanner.nextInt();
        System.out.println("Ingrese segundo número: ");
        int b = scanner.nextInt();

        return a + b;
    }



    static void hackearNasa() {
        System.out.println("Hackeando la nasa 😎");
        System.out.println("#");
        System.out.println("##");
        System.out.println("###");
        System.out.println("####");
        System.out.println("Listo, eres hackerman!");
    }



}

*/




/*

public class Main {
    public static void main(String[] args) {
        int r = suma(1,2);
        int c = 25;

        System.out.println(r);

    }

    static int suma(int a, int b) {
        return a + b;

    }


}

*/




/*

public class Main {
    public static void main(String[] args) {
        int r = suma(new int[] { 1, 2, 3, 4, 5});

        System.out.println(r);

    }

    static int suma(int[] numeros) {
        int resultado = 0;
        for (int numero : numeros) {
            resultado += numero;
        }

        return resultado;

    }


}

*/



/*

public class Main {
    public static void main(String[] args) {
        int resultado = suma(12,25, 45);
        int resultado2 = suma(1,2);
        System.out.println(resultado);

        String texto = suma();
        System.out.println(texto);

    }


    static int suma(int a, int b){
        return a + b;
    }

    static int suma(int a, int b, int c) {
        return a + b + c;
    }

    static String suma() {
        return "Hola mundo";
    }


}

*/


/*

public class Main {
    public static void main(String[] args) {
        int resultado = suma(12,25);
        System.out.println(resultado);

    }


    static int suma(int a, int b){
        return a + b;
    }


}

*/


/*

public class Main {
    public static void main(String[] args) {
        miMetodo("Nicolás", 25);
        miMetodo("Chanchito felíz", 30);

    }

    static void miMetodo(String nombre, int edad) {
        System.out.println("Hola " + nombre + ", tu edad es: " + edad);
    }

}

*/


/*

public class Main {
    public static void main(String[] args) {
        miMetodo();
        miMetodo();
        miMetodo();
        otroMetodo();
        otroMetodo();

    }

    static void miMetodo() {
        System.out.println("Hola Mundo");
    }

    static void otroMetodo() {
        System.out.println("Chanchito feliz");

    }

}

*/




/*

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String input = "";

        terminal : while (true) {
            System.out.println("Ingresa una opción: ");
            System.out.println("1. Calculadora");
            System.out.println("2. Hackear la nasa");
            System.out.println("3. Salir");

            input = scanner.next().toLowerCase();

            switch (input) {
                case "1" :
                    System.out.println("Ingrese un número: ");
                    int a = scanner.nextInt();
                    System.out.println("Ingrese segundo número: ");
                    int b = scanner.nextInt();
                    System.out.println("El resultado es: ");
                    System.out.println(a + b);
                    break;
                case "2" :
                    System.out.println("Hackeando la nasa 😎");
                    System.out.println("#");
                    System.out.println("##");
                    System.out.println("###");
                    System.out.println("####");
                    System.out.println("Nasa hackeada, eres hackerman!");
                    break;
                case "3" :
                    System.out.println("Chao mundo");
                    break terminal;
                default:
                    System.out.println("Comando inválido");
                    break;

            }

        }


    }

}


*/




/*

public class Main {
    public static void main(String[] args) {
        String[] personajes = { "Tortuga", "Caballo", "Chanchito feliz"};

        //for (int i = 0; i < personajes.length; i++){
        //    System.out.println(personajes[i]);

        //}


        for (String personaje: personajes) {
            System.out.println(personaje);
        }

    }

}

*/



/*

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String input = "";

        while (true) {
            System.out.println("Ingrese un comando: ");
            input = scanner.next().toLowerCase();

            if (input.equals("salir")){
                break;
            }

            if (input.equals("continuar")){
                continue;
            }

            System.out.println("Esta linea no se deberá ejecutar");

        }

        System.out.println("Terminó el loop");

    }

}

*/


/*

public class Main {
    public static void main(String[] args) {
        int i = 2;
        do {
            System.out.println(i);
            i++;

        } while (i < 5);

    }

}

*/



/*

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String input = "";

        while (!input.equals("salir")) {
            System.out.println("Ingresa comando: ");
            input = scanner.next().toLowerCase();
            System.out.println(input);

        }

        System.out.println("Terminó el loop");

    }

}

*/


/*

public class Main {
    public static void main(String[] args) {
        int i = 0;

        while (i < 5) {
            System.out.println("Hola Mundo " + i);
            i++;

        }

        System.out.println("Saliendo del loop");

    }

}

*/



/*

public class Main {
    public static void main(String[] args) {
        String[] textos = {"Hola Mundo", "Usuario 1", "Chanchito feliz"};

        for (int i = 0; i < 5; i++){
            System.out.println("Hola Mundo "+ i);

        }

        System.out.println("Que estamos fuera del for");

    }

}

*/





/*

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Ingrese un número: ");
        int numero = scanner.nextInt();
        if (numero % 2 == 0) {
            System.out.println("El número es par.");
        } else {
            System.out.println("El número es impar.");
        }

        if (numero % 3 == 0 && numero % 4 == 0) {
            System.out.println("El número es divisible por 3 y por 4");
        } else if (numero % 4 == 0) {
            System.out.println("El número es divisible por 4");
        } else if (numero % 3 == 0) {
            System.out.println("El número es divisible por 3");
        }

    }
}

*/









/*

public class Main {
    public static void main(String[] args) {
        String action = "listar";

        switch (action) {
            case "agregar" :
                System.out.println("Agregando");
                break;
            case "eliminar" :
                System.out.println("Eliminando recursos");
                break;
            default:
                System.out.println("Acción por defecto");
        }

    }
}


*/






/*

public class Main {
    public static void main(String[] args) {
        int edad = 25;
        String mensaje = edad > 17 ? "Puede votar" : "No puede votar";

        System.out.println(mensaje);

    }
}

*/




/*

public class Main {
    public static void main(String[] args) {
        String mensaje = "Seco para programar";

        if (true) {
            mensaje = "Hola Mundo";
        }
        System.out.println(mensaje);
        System.out.println("fin de la aplicación");

    }
}

*/




/*

public class Main {
    public static void main(String[] args) {
        int edad = 18;
        String movieClassification = "R18";

        boolean isWithAdult = true;

        boolean isRestricted = movieClassification.contains("R");


        if (!isRestricted){
            System.out.println("Puedes ver la película");
        } else if (edad > 17) {
            System.out.println("Puedes ver la película igual");
            
        } else if (isWithAdult && movieClassification.contains("RP")) {
            System.out.println("Viene con un adulto, puede ver la película");
            
        } else {
            System.out.println("No puedes ver la película");
        }


    }
}

*/




/*

public class Main {
    public static void main(String[] args) {
        boolean a = true;
        boolean b = false;

        boolean c = a || b;
        boolean d = a && b;


        System.out.println(c);
        System.out.println(d);

        boolean x = !a;

        System.out.println(x);



        boolean isAdult = true;
        boolean isActive = false;
        boolean isPremium = true;
        boolean isOn = true;

        String coupon = "chanchito_feliz";

        boolean promo = coupon.equals("ultimate_java") || coupon.equals("chanchito_feliz");

        boolean hasFunds = true;

        boolean canPurchase = isAdult && isActive && hasFunds;



    }
}

*/



/*

public class Main {
    public static void main(String[] args) {
        int a = 10;
        int b = 10;

        System.out.println(a == b);
        System.out.println(a != b);
        System.out.println(a > b);
        System.out.println(a >= b);

        System.out.println(a < b);
        System.out.println(a <= b);


    }
}

*/




/*
public class Main {
    public static void main(String[] args) {
        var x = 5;

    }
}

*/




/*

public class Main {
    public static void main(String[] args) {
        String a = new String("Hola Mundo");
        String b = a;
        String c = a.toUpperCase();
        System.out.println(c);

    }
}
*/


/*

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        /**
         * crear una calculadora que reciba
         * 2 numeros y luego imprima el resultado de la
         * suma de estos dos números
         */

//        System.out.println("Esta es una aplicación de calculadora");
//        System.out.println("Ingrese el primer número:");
//        Scanner scanner = new Scanner(System.in);
//        int valorA = scanner.nextInt();
//        System.out.println("Ingrese el segundo número:");
//        int valorB = scanner.nextInt();
//        System.out.println("El resultado de la suma es:");

//        System.out.println(valorA+valorB);


//    }
//}




/*

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Ingresa tu edad:");
        byte valor = scanner.nextByte();
        System.out.println("Tu edad es: ");
        System.out.println(valor);

    }
}


 */




/*

public class Main {
    public static void main(String[] args) {
        System.out.println(Math.abs(-15));
        System.out.println(Math.ceil(10.0001));
        System.out.println(Math.floor(10.9999));

        System.out.println(Math.max(15, 25));
        System.out.println(Math.min(15, 25));

        System.out.println(Math.round(15.5));

        double random = Math.random();
        System.out.println((int) (random * 100));

    }
}

*/



/*

public class Main {
    public static void main(String[] args) {
        // Conversión implicita
        byte a = 1;
        double b = 15.15;
        double c = a + b;
        System.out.println(c);

        // Conversión explicita
        int x = 15;
        double y = 15.015;
        int z = x + (int) y;
        System.out.println(z);

        String j = "1.1";
        int k = 5;
        double l = Double.parseDouble(j) + k ;
        System.out.println(l);


    }
}

*/





/*

public class Main {
    public static void main(String[] args) {
        /**
         * PEMDAS
         * parentesis
         * potencia
         * multiplicación
         * division
         * suma
         * resta
         */
//        int r = (5 + 3) * 2;
//        System.out.println(r);

//    }
//}

//*/






/*

public class Main {
    public static void main(String[] args) {
        int a = 2 + 2;
        int b = 2 - 2;
        int c = 3 * 3;
        int m = 4 % 3;
        float d = 10f / 3f;

        int x = 5;
        //int y = x++;
        x += 5;
        System.out.println(x);
        //System.out.println(y);

    }
}


 */



//public class Main {
//    public static void main(String[] args) {
//        // Esto es un comentario de una linea.

//        /**
//         */

//        final String empresa = "Hola Mundo Limited";
//        System.out.println(empresa);

//    }
//}




/*

public class Main {
    public static void main(String[] args) {
        final String empresa = "Hola Mundo Limited";
        empresa = "Chanchito feliz";
        System.out.println(empresa);

    }
}

*/


/*

import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        int[][][] numeros = new int[3][2][2];
        numeros[0][0][0]= 5;

        System.out.println(Arrays.deepToString(numeros));


    }
}

*/


/*

import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        int[] numeros = { 0, 1, 2, 3, 4};
        numeros[0] = 5;
        numeros[4] = 7;

        System.out.println(Arrays.toString(numeros));
        System.out.println(numeros.length);
        Arrays.sort(numeros);
        System.out.println(Arrays.toString(numeros));

    }
}

*/



/*

public class Main {
    public static void main(String[] args) {
        String texto = "Hola \nMund\to";
        System.out.println(texto);

    }
}

 */




/*

public class Main {
    public static void main(String[] args) {
        String text = "Hola Mundo!";

        int largo = text.length();
        System.out.println(largo);

        String texto = text.replace("Hola", "Chao");
        System.out.println(texto);

        System.out.println(texto.endsWith("undo!"));
        System.out.println(texto.startsWith("Ch"));
        System.out.println(texto.contains("und"));
        System.out.println(texto.indexOf("Mund"));

        System.out.println(texto.toUpperCase());
        System.out.println(texto.toLowerCase());

        String malo = "   chanchito feliz  ";
        System.out.println(malo.trim());
        System.out.println(malo);

    }
}

*/



/*

public class Main {
    public static void main(String[] args) {
        float age = 15.5f;
        System.out.println(age);

        boolean isActive = false;
        char curso = 'a';
        System.out.println(isActive);
        System.out.println(curso);

    }
}

 */