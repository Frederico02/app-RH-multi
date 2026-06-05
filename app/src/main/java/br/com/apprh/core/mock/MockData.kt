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

    val stories = listOf(
        Story("st_1", "Semana de Bem-Estar", "https://picsum.photos/seed/story1/400/600", "MultiRH", false, LocalDateTime.now().plusHours(20)),
        Story("st_2", "Resultados Q3 2025", "https://picsum.photos/seed/story2/400/600", "Diretoria", false, LocalDateTime.now().plusHours(18)),
        Story("st_3", "Novos Benefícios", "https://picsum.photos/seed/story3/400/600", "Benefícios", true, LocalDateTime.now().plusHours(15)),
        Story("st_4", "Aniversariantes do Mês", "https://picsum.photos/seed/story4/400/600", "MultiRH", false, LocalDateTime.now().plusHours(22)),
        Story("st_5", "Treinamento Liderança", "https://picsum.photos/seed/story5/400/600", "Gestão", true, LocalDateTime.now().plusHours(10))
    )

    val posts = listOf(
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
        CorporateApp("app_12", "Avaliação de Desempenho", "Processo de performance anual", null, AppCategory.REQUESTS, "apprh://performance", null, false, true, false)
    )

    val notifications = listOf(
        AppNotification("n_1", "Nova vaga compatível!", "Engenheiro Android Sênior combina 92% com seu perfil. Candidate-se agora.", NotificationType.JOB, false, LocalDateTime.now().minusMinutes(15), "apprh://jobs/job_001"),
        AppNotification("n_2", "Seu holerite de maio está disponível", "Acesse agora no aplicativo Holerite.", NotificationType.FEED, false, LocalDateTime.now().minusHours(3), "apprh://payroll"),
        AppNotification("n_3", "Campanha de Vacinação — Confirme presença", "Prazo: 5 de junho. Clique para confirmar.", NotificationType.URGENT, false, LocalDateTime.now().minusDays(1), null),
        AppNotification("n_4", "Candidatura em análise", "Sua candidatura para Analista de RH Pleno está sendo avaliada.", NotificationType.JOB, true, LocalDateTime.now().minusDays(2), "apprh://jobs/job_002"),
        AppNotification("n_5", "Política de Home Office atualizada", "Nova política válida a partir de janeiro de 2026.", NotificationType.FEED, true, LocalDateTime.now().minusDays(3), null)
    )
}
