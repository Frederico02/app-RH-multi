package br.com.apprh.domain.model

data class CorporateApp(
    val id: String,
    val name: String,
    val description: String,
    val iconUrl: String?,
    val category: AppCategory,
    val deepLink: String?,
    val externalUrl: String?,
    val isAvailable: Boolean,
    val isNew: Boolean,
    val isFavorited: Boolean,
    val badgeCount: Int = 0
)

enum class AppCategory(val label: String) {
    PAYROLL("Folha de Pagamento"),
    TIME("Ponto e Jornada"),
    VACATION("Férias e Afastamentos"),
    BENEFITS("Benefícios"),
    REQUESTS("Solicitações"),
    DOCUMENTS("Documentos"),
    TRAINING("Treinamentos"),
    APPROVALS("Aprovações"),
    SYSTEMS("Sistemas"),
    COMMUNICATION("Comunicação"),
    TRANSPORT("Transporte")
}
