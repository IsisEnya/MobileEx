import java.time.format.TextStyle
import java.util.Locale

data class Requisito(
    val mensagemErro: String,
    val validacao: (String) -> Boolean
)

fun main() {

    val palavraObrigatoria = "cafe"

    val senhorDosAneis = listOf(
        "Frodo",
        "Sam",
        "Marry",
        "Pippin",
        "Gandalf",
        "Legolas",
        "Gimli",
        "Aragorn",
        "Boromir",
    )

    val listaDeRegras = listOf(

        Requisito("Mínimo de 5 caracteres") { senha ->
            senha.length >= 5
        },

        Requisito("Deve conter pelo menos uma letra maiúscula") { senha ->
            senha.any { it.isUpperCase() }
        },

        Requisito("Deve conter pelo menos um número") { senha ->
            senha.any { it.isDigit() }
        },

        Requisito("Deve conter a palavra \"$palavraObrigatoria\"") { senha ->
            senha.lowercase().contains(palavraObrigatoria.lowercase())
        },

        Requisito("Deve conter o ano do Hexa (2026)") { senha ->
            senha.contains("2026")
        },


        Requisito("A soma dos números da senha deve ser maior ou igual a 15") { senha ->
            senha.filter { it.isDigit() }
                .map { it.digitToInt() }
                .sum() >= 15
        },
        
        Requisito("Deve conter pelo menos um emoji ❄ ou outro emoji qualquer") { senha ->
            senha.any { it.code in 0x1F600..0x1F64F || it == '❄' }
        },

        Requisito("A senha deve conter o nome de um personagem da Sociedade do Anel") { senha ->
            val senhaLower = senha.lowercase()

            senhorDosAneis.any { personagem ->
                senhaLower.contains(personagem.lowercase())
            }
        }
    )

    var senhaAprovada = false

    // erro um por vez
    do {
        println("\nDigite sua senha absoluta:")
        val entrada = readLine() ?: ""

        var erroEncontrado: String? = null

        for (regra in listaDeRegras) {
            if (!regra.validacao(entrada)) {
                erroEncontrado = regra.mensagemErro
                break
            }
        }

        if (erroEncontrado != null) {
            println("❌ ERRO: $erroEncontrado")
        } else {
            println("✅ SUCESSO! Senha aceita")
            senhaAprovada = true
        }

    } while (!senhaAprovada)
}
