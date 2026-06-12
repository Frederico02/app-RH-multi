package br.com.apprh.core.mock

import br.com.apprh.domain.model.*
import java.time.LocalDate
import java.time.LocalDateTime

object MockData {

    val user = User(
        id = "usr_001",
        cpf = "02044213656",
        preferredName = "Frederico",
        fullName = "Frederico Almeida",
        email = "frederico.almeida@grupomultilaser.com",
        phone = "(11) 99876-5432",
        photoUrl = null,
        position = "Analista de Suporte PL",
        department = "Tecnologia da Informação",
        manager = "Cesar Vilella",
        admissionDate = LocalDate.of(2022, 9, 2),
        address = Address(
            street = "Av. Paulista",
            number = "1578",
            complement = "Apto 42",
            neighborhood = "Bela Vista",
            city = "São Paulo",
            state = "SP",
            zipCode = "01310-200"
        ),
        skills = listOf("Suporte Técnico", "ITSM", "Service Desk", "Windows Server", "ITIL", "ServiceNow"),
        certifications = listOf("ITIL Foundation v4", "CompTIA A+"),
        achievements = listOf(
            Achievement("ach_1", "Colaborador Destaque", "Reconhecido pelo time de TI", null, LocalDate.of(2023, 12, 1)),
            Achievement("ach_2", "2 Anos de Empresa", "Parabéns pela trajetória!", null, LocalDate.of(2024, 9, 2))
        )
    )

    val danielUser = User(
        id = "usr_002",
        cpf = "29154851866",
        preferredName = "Daniel",
        fullName = "Daniel Barbosa",
        email = "daniel.barbosa@grupomultilaser.com.br",
        phone = "(11) 98765-4321",
        photoUrl = null,
        position = "Gerente de Digital",
        department = "Tecnologia da Informação",
        manager = "Alexandre Pachini",
        admissionDate = LocalDate.of(2018, 6, 10),
        address = Address(
            street = "Rua das Acácias",
            number = "350",
            complement = "Apto 12",
            neighborhood = "Jardim Europa",
            city = "São Paulo",
            state = "SP",
            zipCode = "01412-000"
        ),
        skills = listOf("Gestão de Pessoas", "Recrutamento & Seleção", "DHO", "Legislação Trabalhista"),
        certifications = listOf("MBA em Gestão de RH", "SHRM-CP"),
        achievements = listOf(
            Achievement("ach_d1", "Colaborador Destaque", "Reconhecido pela equipe de G&G", null, LocalDate.of(2023, 6, 1)),
            Achievement("ach_d2", "6 Anos de Empresa", "Parabéns pela trajetória!", null, LocalDate.of(2024, 6, 10))
        )
    )

    val testUser = User(
        id = "usr_test",
        cpf = "00000000000",
        preferredName = "Mariana",
        fullName = "Mariana Costa",
        email = "teste_RH@grupomultilaser.com.false",
        phone = "(35) 99000-0000",
        photoUrl = null,
        position = "Analista de Recursos Humanos",
        department = "Gente & Gestão",
        manager = "Patricia Lima",
        admissionDate = LocalDate.of(2024, 1, 15),
        address = Address(
            street = "Rua das Flores",
            number = "100",
            complement = null,
            neighborhood = "Centro",
            city = "Extrema",
            state = "MG",
            zipCode = "37640-000"
        ),
        skills = listOf("Recrutamento & Seleção", "DHO", "Excel", "Power BI"),
        certifications = listOf("Técnico em RH"),
        achievements = listOf(
            Achievement("ach_t1", "Onboarding Concluído", "Bem-vinda ao MultiRH!", null, LocalDate.of(2024, 1, 15))
        )
    )

    private const val PKG = "br.com.apprh"
    private fun res(name: String) = "android.resource://$PKG/drawable/$name"

    val stories = listOf(
        Story("st_1", "Dinheiro & Emoções", res("story_emocoes"), "Multi Comunica", false, LocalDateTime.now().plusHours(23)),
        Story("st_2", "Google Chat Oficial", res("story_googlechat"), "Comunicação", false, LocalDateTime.now().plusHours(22)),
        Story("st_3", "Nova Razão Social", res("story_razaosocial"), "Gente & Gestão", false, LocalDateTime.now().plusHours(20)),
        Story("st_4", "Vamos, Brasil!", res("story_brasil"), "Gente & Gestão", false, LocalDateTime.now().plusHours(18)),
        Story("st_5", "T&D Junho/26", res("story_treinamento"), "T&D", false, LocalDateTime.now().plusHours(21))
    )

    val posts = listOf(
        Post(
            id = "post_ws1",
            title = "Treinamento Google WorkSpace — 12/06 das 14h às 16h",
            body = "Olá, Multilover! Quer aproveitar ao máximo as ferramentas do Google Workspace no seu dia a dia? O Google Workspace reúne Gmail, Drive, Agenda, Meet e Documentos para facilitar a comunicação, a colaboração e a produtividade. Participe do nosso treinamento e descubra como usar essas ferramentas de forma mais rápida, inteligente e colaborativa.\n\nAtenção: esse treinamento NÃO será gravado.\n\nData: 12/06 · Horário: 14h às 16h\nClique no link da intranet para garantir sua vaga!",
            imageUrl = null,
            author = PostAuthor("Multitech", "Treinamento & Desenvolvimento", null),
            category = PostCategory.EVENT,
            publishedAt = LocalDateTime.now().minusMinutes(30),
            likesCount = 87,
            commentsCount = 14,
            isLiked = false,
            isFavorited = false,
            isUrgent = false,
            tags = listOf("treinamento", "google-workspace", "multitech", "produtividade")
        ),
        Post(
            id = "post_aud1",
            title = "Save the Date — Auditoria Externa ABNT · 12/06 · 1ª Etapa",
            body = "Auditoria Externa ABNT — Rótulo Ecológico\n\nEscopo: Desktop Multilaser UT Series; Desktop Multilaser UP Series; Notebook Multilaser UL Series; Monitor Multilaser MN Series; e Servidor Multilaser/ZTE REDES.\n\nItens a Serem Avaliados na Auditoria de 1ª Etapa: Análise de todos os requisitos que não se concentram na qualidade do produto, conforme estabelecido pela PE – 351.02 Rótulo Ecológico para Bens de Informática.\n\nDúvidas? Contate: tamires.silva / paula.oliveira",
            imageUrl = null,
            author = PostAuthor("Informativo Qualidade", "Qualidade", null),
            category = PostCategory.ANNOUNCEMENT,
            publishedAt = LocalDateTime.now().minusHours(2),
            likesCount = 43,
            commentsCount = 6,
            isLiked = false,
            isFavorited = false,
            isUrgent = true,
            tags = listOf("auditoria", "abnt", "qualidade", "rótulo-ecológico")
        ),
        Post(
            id = "post_copa",
            title = "Vamos, Brasil! Cronograma Copa do Mundo — Unidade Extrema",
            body = "A Copa do Mundo chegou e o Grupo Multilaser preparou um cronograma especial para você acompanhar os jogos da Seleção Brasileira!\n\nCalendário Copa do Mundo — Grupo C:\n• 13/06 – sábado – Brasil x Marrocos – 19h (Brasília)\n• 19/06 – sexta – Brasil x Haiti – 21h30 (Brasília)\n• 24/06 – quarta – Brasil x Escócia – 19h (Brasília)\n\n2º Turno:\n• 19/06 e 24/06 — Colaboradores que optaram por assistir ao jogo: assistem na fábrica. Colaboradores que optaram por não assistir: trabalham normalmente.\n\nVamos torcer pela nossa Seleção e mostrar a força do nosso time!",
            imageUrl = null,
            author = PostAuthor("Gente & Gestão", "Extrema", null),
            category = PostCategory.EVENT,
            publishedAt = LocalDateTime.now().minusHours(3),
            likesCount = 412,
            commentsCount = 78,
            isLiked = true,
            isFavorited = false,
            isUrgent = false,
            tags = listOf("copa-do-mundo", "brasil", "extrema", "gente-gestão")
        ),
        Post(
            id = "post_mid1",
            title = "Multideia — Suas Ideias do 1° Ciclo Ainda Têm Muito Valor!",
            body = "Aqui, TODAS as ideias são bem-vindas! Toda ideia pode transformar o futuro!\n\nPropostas que usam IA para reduzir custos têm prioridade e maior potencial de ganho. Inovação não tem limites — sua ideia também pode ganhar!\n\nNão conseguiu implementar? RELANCE AGORA!\n\nResgate sua ideia: Você teve uma ideia aprovada anteriormente, mas não conseguiu executá-la? Agora é a hora de recomeçar! Traga sua ideia de volta e inscreva-a no 2° Ciclo.\n\nComo participar:\n1. Acesse a plataforma Multideia\n2. Cadastre novamente a sua ideia\n3. Aproveite para atualizá-la ou melhorá-la\n4. Conecte-a com a tecnologia, se possível!\n\nPremiação: Vouchers de até R$ 500,00 + TV Multi 43\"",
            imageUrl = null,
            author = PostAuthor("Inovação", "Multideia", null),
            category = PostCategory.CAMPAIGN,
            publishedAt = LocalDateTime.now().minusHours(5),
            likesCount = 201,
            commentsCount = 33,
            isLiked = false,
            isFavorited = true,
            isUrgent = false,
            tags = listOf("multideia", "inovação", "ideias", "premiação")
        ),
        Post(
            id = "post_000",
            title = "Papo com CEO & Cia — 09/06 às 15h00",
            body = "Prepare-se para o nosso próximo bate-papo! Retomamos as perguntas que ficaram abertas no encontro de maio, agora com suas respostas. Participe e interaja diretamente com André Poroger. Acesse pelo link disponível na intranet.",
            imageUrl = null,
            author = PostAuthor("Gente & Gestão", "MultiRH", null),
            category = PostCategory.EVENT,
            publishedAt = LocalDateTime.now().minusHours(1),
            likesCount = 312,
            commentsCount = 47,
            isLiked = false,
            isFavorited = false,
            isUrgent = false,
            tags = listOf("papo-com-ceo", "evento", "liderança", "gente-gestão")
        ),
        Post(
            id = "post_00a",
            title = "Atualização da Nossa Razão Social",
            body = "Agora é oficial! Informamos que a razão social da companhia foi alterada de Grupo Multi S.A. para Grupo Multilaser S.A. O endereço e número do CNPJ não têm alterações. O que você precisa fazer: avise seus fornecedores e parceiros da atualização da Razão Social e peça essa atualização nas novas NFs geradas. O que não muda: nosso propósito de simplificar a vida através da tecnologia, nosso compromisso com clientes, parceiros e consumidores, a qualidade e inovação dos nossos produtos e serviços e nossa paixão por evoluir. Seguimos juntos, construindo o futuro com tecnologia que transforma, conecta e faz a diferença todos os dias.",
            imageUrl = null,
            author = PostAuthor("Comunicação Corporativa", "Grupo Multilaser", null),
            category = PostCategory.ANNOUNCEMENT,
            publishedAt = LocalDateTime.now().minusHours(4),
            likesCount = 489,
            commentsCount = 63,
            isLiked = false,
            isFavorited = false,
            isUrgent = false,
            tags = listOf("comunicado", "razão-social", "institucional", "multilaser")
        ),
        Post(
            id = "post_001",
            title = "Resultados Excepcionais no Terceiro Trimestre",
            body = "Temos o prazer de compartilhar que a empresa alcançou resultados históricos no Q3 2025. Crescimento de 34% em receita e expansão para três novos mercados. Este sucesso é fruto do esforço coletivo de todos os colaboradores. Agradecemos a dedicação de cada um!\n\nConfira os detalhes no relatório completo disponível no portal de documentos.",
            imageUrl = "https://picsum.photos/seed/post1/800/400",
            author = PostAuthor("Diretoria Executiva", "CEO & Co-Founder", null),
            category = PostCategory.NEWS,
            publishedAt = LocalDateTime.now().minusHours(2),
            likesCount = 247,
            commentsCount = 38,
            isLiked = false,
            isFavorited = true,
            isUrgent = false,
            tags = listOf("resultados", "crescimento", "empresa")
        ),
        Post(
            id = "post_002",
            title = "Nova Política de Home Office — Vigência a partir de Janeiro",
            body = "A partir de janeiro de 2026, todos os colaboradores elegíveis poderão optar pelo modelo híbrido de trabalho, com até 3 dias remotos por semana. O RH divulgará em breve o formulário de solicitação e as regras detalhadas.\n\nPara dúvidas, entre em contato com seu gestor ou abra um chamado no portal de RH.",
            imageUrl = "https://picsum.photos/seed/post2/800/400",
            author = PostAuthor("Multilaser Pessoas", "HRBP", null),
            category = PostCategory.ANNOUNCEMENT,
            publishedAt = LocalDateTime.now().minusHours(5),
            likesCount = 512,
            commentsCount = 89,
            isLiked = true,
            isFavorited = false,
            isUrgent = false,
            tags = listOf("home-office", "política", "rh")
        ),
        Post(
            id = "post_003",
            title = "Campanha de Vacinação Corporativa — Confirme sua Presença",
            body = "A campanha anual de vacinação contra gripe acontecerá nos dias 10, 11 e 12 de junho, das 8h às 17h, na sala de convenções do 2º andar. Confirme sua presença pelo portal de saúde até 5 de junho.",
            imageUrl = "https://picsum.photos/seed/post3/800/400",
            author = PostAuthor("Saúde Ocupacional", "Médico do Trabalho", null),
            category = PostCategory.CAMPAIGN,
            publishedAt = LocalDateTime.now().minusDays(1),
            likesCount = 134,
            commentsCount = 12,
            isLiked = false,
            isFavorited = false,
            isUrgent = true,
            tags = listOf("saúde", "vacinação", "bem-estar")
        ),
        Post(
            id = "post_004",
            title = "Seja Bem-Vindo, Time de São Paulo!",
            body = "Com grande alegria, recebemos 45 novos colaboradores que chegam para fortalecer nosso time na unidade São Paulo. A integração acontece esta semana com atividades presenciais e virtuais. Vamos juntos!",
            imageUrl = "https://picsum.photos/seed/post4/800/400",
            author = PostAuthor("MultiRH", "Recrutamento & Seleção", null),
            category = PostCategory.EVENT,
            publishedAt = LocalDateTime.now().minusDays(2),
            likesCount = 398,
            commentsCount = 57,
            isLiked = true,
            isFavorited = true,
            isUrgent = false,
            tags = listOf("novos-colaboradores", "integração", "boas-vindas")
        ),
        Post(
            id = "post_005",
            title = "PLR 2025 — Critérios e Cronograma Divulgados",
            body = "O programa de Participação nos Lucros e Resultados 2025 terá seus critérios publicados a partir desta semana. Consulte o portal de benefícios para conferir as metas individuais e coletivas que influenciam o cálculo.",
            imageUrl = "https://picsum.photos/seed/post5/800/400",
            author = PostAuthor("Remuneração & Benefícios", "Especialista", null),
            category = PostCategory.BENEFIT,
            publishedAt = LocalDateTime.now().minusDays(3),
            likesCount = 621,
            commentsCount = 104,
            isLiked = false,
            isFavorited = false,
            isUrgent = false,
            tags = listOf("plr", "benefícios", "remuneração")
        )
    )

    val jobs = listOf(
        Job(
            id = "job_001",
            title = "Auxiliar Administrativo — PCP",
            department = "PCP",
            location = "Extrema - MG",
            modality = JobModality.ONSITE,
            type = JobType.FULL_TIME,
            salaryRange = SalaryRange(1510.0, 1800.0),
            description = "Responsável por apoiar o planejamento de produção da unidade, abertura de ordens, follow-up de materiais e elaboração de relatórios e gráficos de controle de PCP.",
            requirements = listOf(
                "Ensino médio completo",
                "Conhecimento em pacote office",
                "Mínimo 6 meses de empresa",
                "Perfil dinâmico, proativo e boa gestão de conflitos"
            ),
            benefits = listOf("Vale transporte", "Vale refeição", "Plano de saúde", "PLR", "Gympass"),
            publishedAt = LocalDateTime.now().minusDays(1),
            closingDate = LocalDate.of(2026, 8, 12),
            isFavorited = false,
            applicationStatus = null,
            profileMatch = 0.72f,
            applicantsCount = 18
        ),
        Job(
            id = "job_002",
            title = "Analista de Suporte de TI Pleno",
            department = "Tecnologia da Informação",
            location = "São Paulo, SP",
            modality = JobModality.HYBRID,
            type = JobType.FULL_TIME,
            salaryRange = SalaryRange(4500.0, 6500.0),
            description = "Responsável pelo atendimento e resolução de chamados técnicos de nível 2, suporte a sistemas corporativos, gestão de ativos de TI e melhoria contínua dos processos de Service Desk.",
            requirements = listOf(
                "Ensino superior completo em TI ou áreas afins",
                "Experiência com ITSM e ServiceNow",
                "Conhecimento em Windows Server e Active Directory",
                "ITIL Foundation certificado ou cursando",
                "Mínimo 6 meses de empresa"
            ),
            benefits = listOf("PLR", "Home office híbrido", "Plano de saúde Bradesco", "Gympass", "Vale refeição R\$45/dia"),
            publishedAt = LocalDateTime.now().minusDays(2),
            closingDate = LocalDate.now().plusDays(18),
            isFavorited = true,
            applicationStatus = ApplicationStatus.IN_REVIEW,
            profileMatch = 0.95f,
            applicantsCount = 34
        ),
        Job(
            id = "job_003",
            title = "Analista de Logística Sênior",
            department = "Logística",
            location = "Extrema - MG",
            modality = JobModality.ONSITE,
            type = JobType.FULL_TIME,
            salaryRange = SalaryRange(7000.0, 10000.0),
            description = "Responsável por coordenar o fluxo de recebimento, armazenagem e expedição de produtos, otimizando processos logísticos e garantindo o cumprimento dos indicadores de desempenho (KPIs).",
            requirements = listOf(
                "Superior completo em Logística, Administração ou Engenharia",
                "3+ anos em logística industrial",
                "Domínio de SAP WM/EWM",
                "Mínimo 1 ano de empresa"
            ),
            benefits = listOf("PLR", "Vale transporte fretado", "Plano de saúde", "Plano odontológico", "Seguro de vida"),
            publishedAt = LocalDateTime.now().minusDays(4),
            closingDate = LocalDate.now().plusDays(14),
            isFavorited = false,
            applicationStatus = null,
            profileMatch = 0.51f,
            applicantsCount = 29
        ),
        Job(
            id = "job_004",
            title = "Estagiário(a) de Gente & Gestão",
            department = "Recursos Humanos",
            location = "São Paulo, SP",
            modality = JobModality.HYBRID,
            type = JobType.INTERNSHIP,
            salaryRange = SalaryRange(1800.0, 2200.0),
            description = "Oportunidade para estudante que deseja iniciar carreira em RH, atuando nos processos de recrutamento & seleção, integração de novos colaboradores, treinamento e desenvolvimento.",
            requirements = listOf(
                "Cursando Psicologia, Administração ou RH",
                "Boa comunicação escrita e verbal",
                "Excel básico/intermediário",
                "Disponibilidade para estágio de 6h"
            ),
            benefits = listOf("Bolsa-auxílio compatível com mercado", "Vale transporte", "Vale refeição", "Plano de saúde", "Horário flexível"),
            publishedAt = LocalDateTime.now().minusHours(8),
            closingDate = LocalDate.now().plusDays(30),
            isFavorited = false,
            applicationStatus = null,
            profileMatch = 0.38f,
            applicantsCount = 87
        )
    )

    val corporateApps = listOf(
        CorporateApp("app_cracha", "Meu Crachá", "Crachá digital com NFC — matrícula 004442", null, AppCategory.SYSTEMS, "apprh://cracha", null, true, false, true),
        CorporateApp("app_01", "Holerite", "Acesse seus contracheques e demonstrativos", null, AppCategory.PAYROLL, "apprh://payroll", null, true, false, true),
        CorporateApp("app_02", "Ponto Eletrônico", "Registro de jornada e banco de horas", null, AppCategory.TIME, "apprh://time-tracking", null, true, false, false, badgeCount = 2),
        CorporateApp("app_03", "Férias", "Solicite e acompanhe suas férias", null, AppCategory.VACATION, "apprh://vacation", null, true, false, false),
        CorporateApp("app_04", "Benefícios", "Consulte e gerencie seus benefícios", null, AppCategory.BENEFITS, "apprh://benefits", null, true, true, true),
        CorporateApp("app_05", "Chamados RH", "Abra solicitações ao time de RH", null, AppCategory.REQUESTS, "apprh://tickets", null, true, false, false),
        CorporateApp("app_06", "Documentos", "Central de documentos corporativos", null, AppCategory.DOCUMENTS, "apprh://documents", null, true, false, false),
        CorporateApp("app_07", "Treinamentos", "Plataforma de desenvolvimento e e-learning", null, AppCategory.TRAINING, "apprh://training", null, true, true, false),
        CorporateApp("app_08", "Aprovações", "Gerencie aprovações pendentes", null, AppCategory.APPROVALS, "apprh://approvals", null, true, false, false, badgeCount = 5),
        CorporateApp("app_09", "SAP", "Acesse o ERP corporativo", null, AppCategory.SYSTEMS, null, "https://sap.empresa.com.br", true, false, false),
        CorporateApp("app_10", "Microsoft 365", "E-mail, Teams e Office", null, AppCategory.COMMUNICATION, null, "https://office.com", true, false, false),
        CorporateApp("app_11", "Portal BI", "Dashboards e relatórios gerenciais", null, AppCategory.SYSTEMS, null, "https://bi.empresa.com.br", false, false, false),
        CorporateApp("app_12", "Avaliação de Desempenho", "Processo de performance anual", null, AppCategory.REQUESTS, "apprh://performance", null, false, true, false),
        CorporateApp("app_fretado", "Fretado", "Rastreie e embarque no seu fretado", null, AppCategory.TRANSPORT, "apprh://fretado", null, true, true, false)
    )

    val notifications = listOf(
        AppNotification("n_1", "Nova vaga compatível!", "Engenheiro Android Sênior combina 92% com seu perfil. Candidate-se agora.", NotificationType.JOB, false, LocalDateTime.now().minusMinutes(15), "apprh://jobs/job_001"),
        AppNotification("n_2", "Seu holerite de maio está disponível", "Acesse agora no aplicativo Holerite.", NotificationType.FEED, false, LocalDateTime.now().minusHours(3), "apprh://payroll"),
        AppNotification("n_3", "Campanha de Vacinação — Confirme presença", "Prazo: 5 de junho. Clique para confirmar.", NotificationType.URGENT, false, LocalDateTime.now().minusDays(1), null),
        AppNotification("n_4", "Candidatura em análise", "Sua candidatura para Analista de RH Pleno está sendo avaliada.", NotificationType.JOB, true, LocalDateTime.now().minusDays(2), "apprh://jobs/job_002"),
        AppNotification("n_5", "Política de Home Office atualizada", "Nova política válida a partir de janeiro de 2026.", NotificationType.FEED, true, LocalDateTime.now().minusDays(3), null)
    )
}
