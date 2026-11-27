<!DOCTYPE html>
<html lang="ar" dir="rtl">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>غرزة وفن | تصميم أم يزن - منصة الكروشيه الاحترافية</title>
    
    <!-- Google Fonts: Cairo & Amiri -->
    <link rel="preconnect" href="https://fonts.googleapis.com">
    <link rel="preconnect" href="https://fonts.gstatic.com" crossorigin>
    <link href="https://fonts.googleapis.com/css2?family=Amiri:ital,wght@0,400;0,700;1,400&family=Cairo:wght@300;400;500;600;700;800&display=swap" rel="stylesheet">
    
    <!-- Tailwind CSS -->
    <script src="https://cdn.tailwindcss.com"></script>
    <script>
        tailwind.config = {
            theme: {
                extend: {
                    colors: {
                        cream: '#FAF7F2',
                        creamCard: '#FFFDF9',
                        sand: '#F2ECE1',
                        sandDark: '#E5DCCB',
                        terracotta: '#C86D51',
                        terracottaDark: '#AD573D',
                        sage: '#3D5A45',
                        sageDark: '#2E4534',
                        sageLight: '#E7EFE9',
                        gold: '#D4A373',
                        goldLight: '#F7EFE4',
                        espresso: '#2C221E',
                        espressoMuted: '#685952'
                    },
                    fontFamily: {
                        sans: ['Cairo', 'sans-serif'],
                        serif: ['Amiri', 'serif']
                    }
                }
            }
        }
    </script>

    <style>
        /* Base Luxury Artisanal Styles */
        body {
            background-color: #FAF7F2;
            color: #2C221E;
            font-family: 'Cairo', sans-serif;
            background-image: 
                radial-gradient(rgba(212, 163, 115, 0.16) 1px, transparent 1px),
                radial-gradient(rgba(61, 90, 69, 0.08) 1px, #FAF7F2 1px);
            background-size: 32px 32px;
            background-position: 0 0, 16px 16px;
            overflow-x: hidden;
        }

        .font-amiri {
            font-family: 'Amiri', serif;
        }

        /* Stitched Couture Border Frame */
        .stitch-frame {
            position: relative;
        }
        .stitch-frame::after {
            content: '';
            position: absolute;
            inset: 7px;
            border: 1.5px dashed rgba(212, 163, 115, 0.45);
            border-radius: inherit;
            pointer-events: none;
        }

        /* Card Elevation & Smooth Transitions */
        .artisan-card {
            transition: transform 0.3s cubic-bezier(0.22, 1, 0.36, 1), box-shadow 0.3s ease, border-color 0.3s ease;
        }
        .artisan-card:hover {
            transform: translateY(-5px);
            box-shadow: 0 18px 34px -10px rgba(44, 34, 30, 0.12);
            border-color: rgba(200, 109, 81, 0.4);
        }

        /* Custom Scrollbar */
        ::-webkit-scrollbar {
            width: 8px;
            height: 8px;
        }
        ::-webkit-scrollbar-track {
            background: #F2ECE1;
        }
        ::-webkit-scrollbar-thumb {
            background: #C86D51;
            border-radius: 9999px;
        }

        /* Hide horizontal scrollbar on filter pills */
        .no-scrollbar::-webkit-scrollbar {
            display: none;
        }
        .no-scrollbar {
            -ms-overflow-style: none;
            scrollbar-width: none;
        }

        /* Gentle Floating Animation */
        @keyframes floatSlow {
            0%, 100% { transform: translateY(0px) rotate(0deg); }
            50% { transform: translateY(-7px) rotate(1.5deg); }
        }
        .animate-float {
            animation: floatSlow 5s ease-in-out infinite;
        }

        /* View Transition */
        @keyframes viewFadeIn {
            from { opacity: 0; transform: translateY(12px); }
            to { opacity: 1; transform: translateY(0); }
        }
        .view-animate {
            animation: viewFadeIn 0.38s ease-out forwards;
        }
    </style>
</head>
<body class="min-h-screen flex flex-col selection:bg-terracotta selection:text-white">

    <!-- Toast Notification Container (Replaces alert() completely) -->
    <div id="toast-container" class="fixed top-5 left-1/2 -translate-x-1/2 z-[100] flex flex-col gap-2 w-11/12 max-w-md pointer-events-none"></div>

    <!-- ===================================================================== -->
    <!-- 1. TOP STICKY PROFESSIONAL NAVIGATION BAR                             -->
    <!-- ===================================================================== -->
    <header class="sticky top-0 z-40 bg-creamCard/95 backdrop-blur-md border-b border-sandDark shadow-sm">
        <div class="max-w-7xl mx-auto px-4 sm:px-6 py-3 flex items-center justify-between gap-3">
            
            <!-- Brand Identity + Designer Signature -->
            <button onclick="navigateTo('home')" class="flex items-center gap-3 text-right group focus:outline-none shrink-0">
                <div class="w-12 h-12 rounded-2xl bg-gradient-to-br from-terracotta/15 to-gold/20 border border-gold/40 flex items-center justify-center shadow-inner group-hover:scale-105 transition">
                    <svg class="w-9 h-9" viewBox="0 0 64 64" fill="none">
                        <circle cx="30" cy="35" r="17" fill="#C86D51"/>
                        <path d="M17 27C25 23 35 23 43 29" stroke="#FAF7F2" stroke-width="2.2" stroke-linecap="round"/>
                        <path d="M14 35C24 30 36 31 46 37" stroke="#FAF7F2" stroke-width="2.2" stroke-linecap="round"/>
                        <path d="M18 43C26 39 34 40 42 45" stroke="#FAF7F2" stroke-width="2.2" stroke-linecap="round"/>
                        <path d="M25 19C21 28 22 40 28 49" stroke="#D4A373" stroke-width="2" stroke-linecap="round"/>
                        <path d="M43 46C50 49 55 45 58 40" stroke="#C86D51" stroke-width="2.5" stroke-linecap="round"/>
                        <!-- Crochet Hook -->
                        <path d="M13 51L51 11" stroke="#3D5A45" stroke-width="3.6" stroke-linecap="round"/>
                        <path d="M51 11C53 9 55 10 54 13C53 15 51 15 50 14" stroke="#3D5A45" stroke-width="3" stroke-linecap="round"/>
                    </svg>
                </div>
                <div>
                    <div class="flex items-center gap-2">
                        <span class="font-amiri text-2xl sm:text-[26px] font-bold text-espresso leading-none">غرزة وفن</span>
                    </div>
                    <span class="inline-block mt-1 text-[11px] font-bold text-sage bg-sageLight px-2 py-0.5 rounded-md border border-sage/20">
                        ✨ تصميم أم يزن
                    </span>
                </div>
            </button>

            <!-- Desktop Navigation Links -->
            <nav class="hidden lg:flex items-center gap-1 bg-sand/80 p-1.5 rounded-2xl border border-sandDark/70">
                <button onclick="navigateTo('home')" data-nav="home" class="nav-btn px-3.5 py-2 rounded-xl text-xs xl:text-sm font-bold transition bg-creamCard text-terracotta shadow-sm">
                    الرئيسية
                </button>
                <button onclick="navigateTo('designs')" data-nav="designs" class="nav-btn px-3.5 py-2 rounded-xl text-xs xl:text-sm font-bold transition text-espressoMuted hover:text-espresso">
                    مكتبة التصاميم
                </button>
                <button onclick="navigateTo('academy')" data-nav="academy" class="nav-btn px-3.5 py-2 rounded-xl text-xs xl:text-sm font-bold transition text-espressoMuted hover:text-espresso">
                    الأكاديمية التعليمية
                </button>
                <button onclick="navigateTo('tools')" data-nav="tools" class="nav-btn px-3.5 py-2 rounded-xl text-xs xl:text-sm font-bold transition text-espressoMuted hover:text-espresso">
                    عدّاد الغرز وحاسبة الخيوط
                </button>
                <button onclick="navigateTo('favorites')" data-nav="favorites" class="nav-btn px-3.5 py-2 rounded-xl text-xs xl:text-sm font-bold transition text-espressoMuted hover:text-espresso flex items-center gap-1.5">
                    <span>المفضلة</span>
                    <span id="nav-fav-badge" class="px-2 py-0.5 text-[11px] rounded-full bg-terracotta/15 text-terracotta font-extrabold">0</span>
                </button>
            </nav>

            <!-- User Auth / Account Controls -->
            <div class="flex items-center gap-2 sm:gap-3">
                <!-- Quick Row Badge -->
                <button onclick="navigateTo('tools')" title="عدّاد الغرز والأسطر" class="hidden sm:flex items-center gap-1.5 px-3 py-2 rounded-xl bg-goldLight hover:bg-gold/25 border border-gold/40 text-espresso text-xs font-bold transition">
                    <span>🔢</span>
                    <span>السطر:</span>
                    <span id="header-row-count" class="bg-terracotta text-white px-2 py-0.5 rounded-lg">0</span>
                </button>

                <!-- Logged Out Button -->
                <button id="header-login-btn" onclick="openAuthModal('login')" class="px-4 py-2.5 rounded-xl bg-sage hover:bg-sageDark text-white text-xs sm:text-sm font-bold shadow-md shadow-sage/20 transition flex items-center gap-2">
                    <span>👤</span>
                    <span>تسجيل الدخول</span>
                </button>

                <!-- Logged In Account Pill -->
                <div id="header-user-pill" class="hidden items-center gap-2 bg-sand px-2.5 py-1.5 rounded-2xl border border-sandDark">
                    <div id="header-avatar" class="w-8 h-8 rounded-full bg-terracotta text-white font-bold text-sm flex items-center justify-center shadow-sm">
                        أ
                    </div>
                    <div class="hidden sm:block text-right">
                        <p id="header-username" class="text-xs font-bold text-espresso max-w-[100px] truncate">متدربة</p>
                        <p id="header-user-role" class="text-[10px] text-sage font-semibold">حساب نشط</p>
                    </div>
                    <button onclick="logoutUser()" title="تسجيل الخروج" class="mr-1 px-2.5 py-1.5 rounded-xl bg-creamCard hover:bg-red-50 text-espressoMuted hover:text-red-600 text-[11px] font-bold border border-sandDark transition">
                        خروج
                    </button>
                </div>
            </div>
        </div>
    </header>

    <!-- ===================================================================== -->
    <!-- 2. MAIN CONTENT CONTAINER                                             -->
    <!-- ===================================================================== -->
    <main class="flex-1 max-w-7xl w-full mx-auto px-4 sm:px-6 pt-6 sm:pt-8 pb-24 lg:pb-14">

        <!-- ================================================================= -->
        <!-- VIEW A: HERO & LANDING OVERVIEW (الرئيسية)                        -->
        <!-- ================================================================= -->
        <section id="view-home" class="view-animate space-y-10">
            
            <!-- Luxury Artisanal Hero Banner -->
            <div class="bg-gradient-to-l from-[#F3EBE0] via-[#F8F3EB] to-creamCard rounded-[2rem] p-6 sm:p-10 lg:p-12 border border-sandDark shadow-sm stitch-frame overflow-hidden relative">
                <div class="grid grid-cols-1 lg:grid-cols-12 gap-8 items-center">
                    
                    <!-- Hero Text & Signature -->
                    <div class="lg:col-span-7 space-y-5 z-10">
                        <!-- Prominent Designer Signature Plaque -->
                        <div class="inline-flex flex-wrap items-center gap-2.5 px-4 py-2 rounded-2xl bg-creamCard border border-gold/60 shadow-sm">
                            <span class="w-2.5 h-2.5 rounded-full bg-terracotta animate-pulse"></span>
                            <span class="font-amiri text-lg font-bold text-sage">إبداع وإشراف: تصميم أم يزن</span>
                            <span class="text-xs text-espressoMuted border-r border-sandDark pr-2.5">منصة تعليمية مجانية للجميع</span>
                        </div>

                        <h1 class="font-amiri text-3xl sm:text-5xl lg:text-[52px] font-bold text-espresso leading-[1.2]">
                            ننسجُ من الخيوط حكاية فنٍّ وإتقان لكل مبتدئة ومحترفة
                        </h1>

                        <p class="text-sm sm:text-base text-espressoMuted leading-relaxed max-w-2xl">
                            مرحباً بكِ في منصة <strong class="text-espresso">غرزة وفن — تصميم أم يزن</strong>؛ مرجعكِ العربي الشامل لتعلم أسرار الكروشيه الاحترافي خطوة بخطوة، مع مكتبة متجددة من الباترونات العصرية المشروحة بدقة وأدوات ذكية ترافقكِ في كل غرزة.
                        </p>

                        <!-- Quick Action CTAs -->
                        <div class="flex flex-wrap items-center gap-3 pt-2">
                            <button onclick="navigateTo('designs')" class="px-6 py-3.5 rounded-2xl bg-terracotta hover:bg-terracottaDark text-white font-bold text-sm shadow-lg shadow-terracotta/25 transition flex items-center gap-2">
                                <span>استكشفي التصاميم الـ 12</span>
                                <span>←</span>
                            </button>
                            <button onclick="navigateTo('academy')" class="px-6 py-3.5 rounded-2xl bg-sage hover:bg-sageDark text-white font-bold text-sm shadow-lg shadow-sage/20 transition flex items-center gap-2">
                                <span>🎓 الأكاديمية التعليمية</span>
                            </button>
                            <button id="hero-auth-cta" onclick="openAuthModal('register')" class="px-5 py-3.5 rounded-2xl bg-creamCard hover:bg-goldLight text-espresso border border-gold/50 font-bold text-sm transition">
                                ✨ إنشاء حساب متدرب
                            </button>
                        </div>

                        <!-- Platform Key Metrics -->
                        <div class="grid grid-cols-3 gap-3 sm:gap-6 pt-4 border-t border-dashed border-sandDark max-w-lg">
                            <div>
                                <span class="block font-amiri text-2xl sm:text-3xl font-bold text-terracotta">12+</span>
                                <span class="text-xs text-espressoMuted font-semibold">تصميم حصري مشروح</span>
                            </div>
                            <div>
                                <span class="block font-amiri text-2xl sm:text-3xl font-bold text-sage">8</span>
                                <span class="text-xs text-espressoMuted font-semibold">دروس أكاديمية مصورة</span>
                            </div>
                            <div>
                                <span class="block font-amiri text-2xl sm:text-3xl font-bold text-gold">100%</span>
                                <span class="text-xs text-espressoMuted font-semibold">شرح عربي احترافي</span>
                            </div>
                        </div>
                    </div>

                    <!-- Hero Custom Artisanal Illustration -->
                    <div class="lg:col-span-5 flex justify-center z-10">
                        <div class="relative w-72 h-72 sm:w-80 sm:h-80 rounded-full bg-creamCard/90 border-2 border-dashed border-gold flex items-center justify-center p-5 shadow-inner animate-float">
                            <svg viewBox="0 0 260 260" class="w-full h-full">
                                <circle cx="130" cy="130" r="102" fill="#FAF7F2"/>
                                <!-- Sage Green Yarn -->
                                <circle cx="88" cy="110" r="38" fill="#3D5A45"/>
                                <path d="M58 100C76 90 100 90 118 102" stroke="#E7EFE9" stroke-width="3" stroke-linecap="round"/>
                                <path d="M54 114C76 104 102 106 122 118" stroke="#E7EFE9" stroke-width="3" stroke-linecap="round"/>
                                <path d="M64 128C80 120 98 121 114 130" stroke="#E7EFE9" stroke-width="3" stroke-linecap="round"/>
                                <!-- Gold Ochre Yarn -->
                                <circle cx="168" cy="116" r="34" fill="#D4A373"/>
                                <path d="M142 108C158 100 176 101 192 111" stroke="#FFFDF9" stroke-width="2.8" stroke-linecap="round"/>
                                <path d="M140 120C158 112 178 114 194 123" stroke="#FFFDF9" stroke-width="2.8" stroke-linecap="round"/>
                                <!-- Terracotta Center Yarn -->
                                <circle cx="130" cy="154" r="45" fill="#C86D51"/>
                                <path d="M94 140C114 128 144 129 166 143" stroke="#FAF7F2" stroke-width="3.2" stroke-linecap="round"/>
                                <path d="M90 155C114 144 146 146 170 159" stroke="#FAF7F2" stroke-width="3.2" stroke-linecap="round"/>
                                <path d="M98 171C118 162 142 163 162 174" stroke="#FAF7F2" stroke-width="3.2" stroke-linecap="round"/>
                                <!-- Wooden Crochet Hooks -->
                                <path d="M46 196L198 44" stroke="#2C221E" stroke-width="6" stroke-linecap="round"/>
                                <path d="M198 44C202 40 206 42 204 47C202 50 198 50 196 48" stroke="#2C221E" stroke-width="5" stroke-linecap="round"/>
                                <path d="M206 194L64 52" stroke="#8C6249" stroke-width="5.5" stroke-linecap="round"/>
                                <!-- Signature Tag Badge -->
                                <rect x="74" y="206" width="112" height="26" rx="13" fill="#3D5A45"/>
                                <text x="130" y="223" text-anchor="middle" fill="#FAF7F2" font-size="11" font-weight="bold" font-family="Cairo">تصميم أم يزن</text>
                            </svg>
                        </div>
                    </div>
                </div>
            </div>

            <!-- Interactive Student Dashboard Strip -->
            <div class="grid grid-cols-1 sm:grid-cols-2 lg:grid-cols-4 gap-4">
                <div onclick="navigateTo('designs')" class="cursor-pointer bg-creamCard p-5 rounded-2xl border border-sandDark flex items-center gap-4 artisan-card">
                    <div class="w-12 h-12 rounded-2xl bg-terracotta/12 text-terracotta flex items-center justify-center text-2xl shrink-0">🧶</div>
                    <div>
                        <p class="text-xs text-espressoMuted font-semibold">مكتبة الباترونات</p>
                        <p class="text-xl font-extrabold text-espresso">12 تصميماً حديثاً</p>
                    </div>
                </div>

                <div onclick="navigateTo('academy')" class="cursor-pointer bg-creamCard p-5 rounded-2xl border border-sandDark flex items-center gap-4 artisan-card">
                    <div class="w-12 h-12 rounded-2xl bg-sageLight text-sage flex items-center justify-center text-2xl shrink-0">🎓</div>
                    <div>
                        <p class="text-xs text-espressoMuted font-semibold">تقدمكِ في الأكاديمية</p>
                        <p class="text-xl font-extrabold text-espresso"><span id="home-lessons-stat">0</span> / 8 دروس</p>
                    </div>
                </div>

                <div onclick="navigateTo('favorites')" class="cursor-pointer bg-creamCard p-5 rounded-2xl border border-sandDark flex items-center gap-4 artisan-card">
                    <div class="w-12 h-12 rounded-2xl bg-goldLight text-terracotta flex items-center justify-center text-2xl shrink-0">❤️</div>
                    <div>
                        <p class="text-xs text-espressoMuted font-semibold">التصاميم المحفوظة</p>
                        <p class="text-xl font-extrabold text-espresso"><span id="home-fav-stat">0</span> في المفضلة</p>
                    </div>
                </div>

                <div onclick="navigateTo('tools')" class="cursor-pointer bg-creamCard p-5 rounded-2xl border border-sandDark flex items-center gap-4 artisan-card">
                    <div class="w-12 h-12 rounded-2xl bg-sand text-espresso flex items-center justify-center text-2xl shrink-0">🔢</div>
                    <div>
                        <p class="text-xs text-espressoMuted font-semibold">عدّاد مشروعكِ الحالي</p>
                        <p class="text-xl font-extrabold text-terracotta"><span id="home-row-stat">0</span> سطر</p>
                    </div>
                </div>
            </div>

            <!-- Featured Masterpieces Showcase -->
            <div class="space-y-5">
                <div class="flex flex-col sm:flex-row sm:items-end justify-between gap-2">
                    <div>
                        <span class="text-xs font-bold text-terracotta">مختارات تصميم أم يزن</span>
                        <h2 class="font-amiri text-3xl font-bold text-espresso">أحدث التصاميم الإبداعية ذات الحرفية العالية</h2>
                    </div>
                    <button onclick="navigateTo('designs')" class="text-sm font-bold text-sage hover:text-terracotta transition flex items-center gap-1">
                        <span>عرض جميع التصاميم الـ 12</span>
                        <span>←</span>
                    </button>
                </div>

                <div id="home-featured-grid" class="grid grid-cols-1 md:grid-cols-2 lg:grid-cols-3 gap-6"></div>
            </div>

            <!-- Designer Message Banner -->
            <div class="bg-sage text-cream rounded-3xl p-6 sm:p-8 shadow-lg relative overflow-hidden stitch-frame">
                <div class="max-w-3xl mx-auto text-center space-y-3 relative z-10">
                    <span class="inline-block px-3.5 py-1 rounded-full bg-white/15 text-gold text-xs font-bold">رسالة إلى كل عاشقة لفن الكروشيه</span>
                    <blockquote class="font-amiri text-2xl sm:text-3xl leading-relaxed">
                        "الكروشيه ليس مجرد خيط وسنارة، بل هو مساحة هدوء تصنعين فيها الجمال بيديكِ. في كل باترون هنا وضعتُ لكِ خلاصة خبرتي ونصائحي العملية لتتقني كل غرزة بثقة وفخر."
                    </blockquote>
                    <p class="text-sm font-bold text-gold pt-1">— أم يزن | مصممة ومؤسسة منصة غرزة وفن</p>
                </div>
            </div>
        </section>

        <!-- ================================================================= -->
        <!-- VIEW B: DESIGNS LIBRARY (مكتبة التصاميم الحديثة - 12 تصميماً)     -->
        <!-- ================================================================= -->
        <section id="view-designs" class="hidden view-animate space-y-6">
            <div class="bg-creamCard rounded-3xl p-6 sm:p-8 border border-sandDark shadow-sm space-y-5">
                <div class="flex flex-col lg:flex-row lg:items-center justify-between gap-4">
                    <div>
                        <span class="text-xs font-bold text-sage bg-sageLight px-3 py-1 rounded-full">إعداد وتصميم أم يزن</span>
                        <h2 class="font-amiri text-3xl sm:text-4xl font-bold text-espresso mt-2">مكتبة التصاميم الحديثة والباترونات التعليمية</h2>
                        <p class="text-sm text-espressoMuted mt-1">12 تصميماً متقناً مع شرح تفصيلي لكل سطر ومربعات تتبع الإنجاز ونصائح احترافية.</p>
                    </div>

                    <!-- Search Input -->
                    <div class="w-full lg:w-80 relative">
                        <input type="text" id="search-input" oninput="renderPatternsGrid()" placeholder="ابحثي باسم التصميم أو الغرزة (مثل: الياسمين)..." class="w-full pl-10 pr-4 py-3 rounded-2xl bg-cream border border-sandDark focus:border-terracotta focus:ring-2 focus:ring-terracotta/20 outline-none text-sm">
                        <span class="absolute left-3.5 top-1/2 -translate-y-1/2 text-espressoMuted">🔍</span>
                    </div>
                </div>

                <!-- Category Filter Pills -->
                <div class="space-y-3 pt-2 border-t border-dashed border-sandDark">
                    <div class="flex items-center gap-2 overflow-x-auto no-scrollbar pb-1">
                        <span class="text-xs font-bold text-espressoMuted ml-1 shrink-0">التصنيف:</span>
                        <button onclick="setCategoryFilter('all')" data-cat="all" class="cat-btn whitespace-nowrap px-4 py-2 rounded-full text-xs font-bold bg-terracotta text-white shadow-sm transition">الكل (12)</button>
                        <button onclick="setCategoryFilter('shawls')" data-cat="shawls" class="cat-btn whitespace-nowrap px-4 py-2 rounded-full text-xs font-bold bg-cream text-espressoMuted border border-sandDark hover:border-terracotta transition">🧣 شالات وأزياء</button>
                        <button onclick="setCategoryFilter('bags')" data-cat="bags" class="cat-btn whitespace-nowrap px-4 py-2 rounded-full text-xs font-bold bg-cream text-espressoMuted border border-sandDark hover:border-terracotta transition">👜 حقائب عصرية</button>
                        <button onclick="setCategoryFilter('amigurumi')" data-cat="amigurumi" class="cat-btn whitespace-nowrap px-4 py-2 rounded-full text-xs font-bold bg-cream text-espressoMuted border border-sandDark hover:border-terracotta transition">🧸 أميجرومي</button>
                        <button onclick="setCategoryFilter('decor')" data-cat="decor" class="cat-btn whitespace-nowrap px-4 py-2 rounded-full text-xs font-bold bg-cream text-espressoMuted border border-sandDark hover:border-terracotta transition">🏡 ديكور منزلي</button>
                        <button onclick="setCategoryFilter('granny')" data-cat="granny" class="cat-btn whitespace-nowrap px-4 py-2 rounded-full text-xs font-bold bg-cream text-espressoMuted border border-sandDark hover:border-terracotta transition">🌼 وحدات الجراني</button>
                    </div>

                    <!-- Difficulty Filter Pills -->
                    <div class="flex items-center gap-2 overflow-x-auto no-scrollbar">
                        <span class="text-xs font-bold text-espressoMuted ml-1 shrink-0">المستوى:</span>
                        <button onclick="setDifficultyFilter('all')" data-diff="all" class="diff-btn whitespace-nowrap px-3.5 py-1.5 rounded-xl text-xs font-bold bg-sage text-white transition">جميع المستويات</button>
                        <button onclick="setDifficultyFilter('مبتدئ')" data-diff="مبتدئ" class="diff-btn whitespace-nowrap px-3.5 py-1.5 rounded-xl text-xs font-bold bg-cream text-espressoMuted border border-sandDark hover:border-sage transition">🌱 مبتدئ</button>
                        <button onclick="setDifficultyFilter('متوسط')" data-diff="متوسط" class="diff-btn whitespace-nowrap px-3.5 py-1.5 rounded-xl text-xs font-bold bg-cream text-espressoMuted border border-sandDark hover:border-sage transition">🌿 متوسط</button>
                        <button onclick="setDifficultyFilter('محترف')" data-diff="محترف" class="diff-btn whitespace-nowrap px-3.5 py-1.5 rounded-xl text-xs font-bold bg-cream text-espressoMuted border border-sandDark hover:border-sage transition">👑 محترف</button>
                    </div>
                </div>
            </div>

            <!-- Patterns Grid Container -->
            <div id="patterns-grid" class="grid grid-cols-1 md:grid-cols-2 lg:grid-cols-3 gap-6"></div>
        </section>

        <!-- ================================================================= -->
        <!-- VIEW C: EDUCATIONAL ACADEMY (الأكاديمية التعليمية - 8 دروس)        -->
        <!-- ================================================================= -->
        <section id="view-academy" class="hidden view-animate space-y-6">
            <div class="bg-creamCard rounded-3xl p-6 sm:p-8 border border-sandDark shadow-sm space-y-4">
                <div class="flex flex-col md:flex-row md:items-center justify-between gap-4">
                    <div>
                        <span class="text-xs font-bold text-terracotta bg-terracotta/10 px-3 py-1 rounded-full">منهج أم يزن التعليمي</span>
                        <h2 class="font-amiri text-3xl sm:text-4xl font-bold text-espresso mt-2">الأكاديمية التعليمية: من الصفر حتى الاحتراف</h2>
                        <p class="text-sm text-espressoMuted mt-1">8 دروس تأسيسية ومتقدمة مدعومة برسوم توضيحية SVG ونصائح عملية لإتقان الحياكة.</p>
                    </div>
                    <div class="bg-sand p-4 rounded-2xl border border-sandDark min-w-[210px]">
                        <div class="flex justify-between text-xs font-bold mb-1.5">
                            <span class="text-espresso">نسبة الإنجاز العام</span>
                            <span id="academy-percent-text" class="text-sage">0%</span>
                        </div>
                        <div class="w-full h-2.5 bg-creamCard rounded-full overflow-hidden border border-sandDark">
                            <div id="academy-progress-bar" class="h-full bg-sage transition-all duration-500" style="width: 0%"></div>
                        </div>
                        <p id="academy-count-text" class="text-[11px] text-espressoMuted mt-1.5 text-center">أكملتِ 0 من 8 دروس</p>
                    </div>
                </div>
            </div>

            <!-- 8 Lessons Grid -->
            <div id="academy-lessons-grid" class="grid grid-cols-1 lg:grid-cols-2 gap-6"></div>
        </section>

        <!-- ================================================================= -->
        <!-- VIEW D: CROCHET TOOLS (عدّاد الغرز + جدول السنارات + حاسبة الخيوط) -->
        <!-- ================================================================= -->
        <section id="view-tools" class="hidden view-animate space-y-8">
            <div>
                <span class="text-xs font-bold text-sage bg-sageLight px-3 py-1 rounded-full">مساعدكِ الذكي أثناء الحياكة</span>
                <h2 class="font-amiri text-3xl sm:text-4xl font-bold text-espresso mt-2">عدّاد الغرز والأسطر ودليل مقاسات السنارات</h2>
                <p class="text-sm text-espressoMuted mt-1">أدوات عملية مصممة لتسهيل حساب الأسطر واختيار المقاس المثالي لكل نوع خيط.</p>
            </div>

            <div class="grid grid-cols-1 lg:grid-cols-12 gap-6">
                
                <!-- 1. Smart Stitch & Row Counter -->
                <div class="lg:col-span-6 bg-creamCard rounded-3xl p-6 sm:p-8 border border-sandDark shadow-sm stitch-frame space-y-6">
                    <div class="flex items-center justify-between">
                        <h3 class="font-amiri text-2xl font-bold text-espresso flex items-center gap-2">
                            <span>🔢</span> عدّاد الغرز والأسطر الذكي
                        </h3>
                        <span class="text-[11px] font-bold text-sage bg-sageLight px-2.5 py-1 rounded-lg">حفظ تلقائي ✓</span>
                    </div>

                    <!-- Project Name & Target Rows -->
                    <div class="grid grid-cols-1 sm:grid-cols-3 gap-3">
                        <div class="sm:col-span-2">
                            <label class="block text-xs font-bold text-espressoMuted mb-1">اسم المشروع الحالي</label>
                            <input type="text" id="tool-project-name" oninput="updateCounterMeta()" placeholder="مثال: شال الباف والصدفة" class="w-full px-3.5 py-2.5 rounded-xl bg-cream border border-sandDark text-sm font-bold text-espresso focus:border-terracotta outline-none">
                        </div>
                        <div>
                            <label class="block text-xs font-bold text-espressoMuted mb-1">الهدف (عدد الأسطر)</label>
                            <input type="number" id="tool-target-rows" min="1" oninput="updateCounterMeta()" placeholder="40" class="w-full px-3.5 py-2.5 rounded-xl bg-cream border border-sandDark text-sm font-bold text-espresso text-center focus:border-terracotta outline-none">
                        </div>
                    </div>

                    <!-- Target Progress Bar -->
                    <div id="counter-target-box" class="bg-sand/70 p-3.5 rounded-2xl border border-sandDark">
                        <div class="flex justify-between text-xs font-bold mb-1.5">
                            <span class="text-espressoMuted">تقدم إنجاز المشروع</span>
                            <span id="counter-target-label" class="text-terracotta">0 / 40 سطر (0%)</span>
                        </div>
                        <div class="w-full h-2.5 bg-creamCard rounded-full overflow-hidden">
                            <div id="counter-target-bar" class="h-full bg-terracotta transition-all duration-300" style="width: 0%"></div>
                        </div>
                    </div>

                    <!-- Main Counters -->
                    <div class="grid grid-cols-2 gap-4">
                        <!-- Row Counter Card -->
                        <div class="bg-cream p-5 rounded-2xl border border-sandDark text-center space-y-2">
                            <span class="text-xs font-bold text-espressoMuted block">الأسطر المنجزة (Rows)</span>
                            <span id="tool-rows-val" class="text-5xl font-extrabold text-terracotta block py-2">0</span>
                            <div class="flex items-center justify-center gap-3">
                                <button onclick="changeCounter('rows', -1)" class="w-12 h-12 rounded-2xl bg-creamCard border border-sandDark hover:bg-sand text-xl font-bold text-espresso transition active:scale-95">-</button>
                                <button onclick="changeCounter('rows', 1)" class="w-12 h-12 rounded-2xl bg-terracotta hover:bg-terracottaDark text-white text-xl font-bold shadow-md transition active:scale-95">+</button>
                            </div>
                        </div>

                        <!-- Stitch Counter Card -->
                        <div class="bg-cream p-5 rounded-2xl border border-sandDark text-center space-y-2">
                            <span class="text-xs font-bold text-espressoMuted block">عدد الغرز (Stitches)</span>
                            <span id="tool-stitches-val" class="text-5xl font-extrabold text-sage block py-2">0</span>
                            <div class="flex items-center justify-center gap-3">
                                <button onclick="changeCounter('stitches', -1)" class="w-12 h-12 rounded-2xl bg-creamCard border border-sandDark hover:bg-sand text-xl font-bold text-espresso transition active:scale-95">-</button>
                                <button onclick="changeCounter('stitches', 1)" class="w-12 h-12 rounded-2xl bg-sage hover:bg-sageDark text-white text-xl font-bold shadow-md transition active:scale-95">+</button>
                            </div>
                        </div>
                    </div>

                    <!-- Reset Action -->
                    <div class="flex items-center justify-between pt-2 border-t border-dashed border-sandDark">
                        <button id="tool-reset-btn" onclick="resetCounters()" class="px-4 py-2 rounded-xl bg-cream hover:bg-red-50 text-espressoMuted hover:text-red-600 border border-sandDark text-xs font-bold transition">
                            ↺ تصفير العدادات
                        </button>
                        <button onclick="changeCounter('stitches', -appState.counter.stitches)" class="px-4 py-2 rounded-xl bg-sageLight text-sage text-xs font-bold hover:bg-sage hover:text-white transition">
                            تصفير الغرز فقط (سطر جديد)
                        </button>
                    </div>
                </div>

                <!-- 2. Yarn Estimator Calculator -->
                <div class="lg:col-span-6 bg-creamCard rounded-3xl p-6 sm:p-8 border border-sandDark shadow-sm space-y-5">
                    <div>
                        <h3 class="font-amiri text-2xl font-bold text-espresso flex items-center gap-2">
                            <span>🧶</span> حاسبة تقدير كمية الخيط
                        </h3>
                        <p class="text-xs text-espressoMuted mt-1">احسبي كمية الخيط التقريبية بالجرام والأمتار قبل شراء البكرات لمشروعكِ.</p>
                    </div>

                    <div class="grid grid-cols-1 sm:grid-cols-2 gap-4">
                        <div>
                            <label class="block text-xs font-bold text-espresso mb-1.5">نوع المشروع</label>
                            <select id="calc-project" onchange="calculateYarn()" class="w-full px-3.5 py-3 rounded-xl bg-cream border border-sandDark text-sm font-bold text-espresso outline-none focus:border-terracotta">
                                <option value="scarf">وشاح شتوي (Scarf)</option>
                                <option value="shawl">شال مثلث متوسط (Shawl)</option>
                                <option value="tote">حقيبة توت متوسطة (Tote Bag)</option>
                                <option value="amigurumi">دمية أميجرومي (25 سم)</option>
                                <option value="baby_blanket">بطانية أطفال (90×90 سم)</option>
                                <option value="cardigan">كارديغان مربعات الجراني</option>
                            </select>
                        </div>

                        <div>
                            <label class="block text-xs font-bold text-espresso mb-1.5">سُمك الخيط المستخدم</label>
                            <select id="calc-weight" onchange="calculateYarn()" class="w-full px-3.5 py-3 rounded-xl bg-cream border border-sandDark text-sm font-bold text-espresso outline-none focus:border-terracotta">
                                <option value="sport">رفيع (Sport / Baby - سنارة 3 ملم)</option>
                                <option value="dk" selected>متوسط ناعم (DK - سنارة 4 ملم)</option>
                                <option value="worsted">متوسط سميك (Worsted - سنارة 5 ملم)</option>
                                <option value="chunky">سميك (Chunky / كليم - سنارة 7 ملم)</option>
                            </select>
                        </div>
                    </div>

                    <!-- Calculation Result Card -->
                    <div id="calc-result-box" class="bg-gradient-to-l from-goldLight to-sand/80 p-5 rounded-2xl border border-gold/40 space-y-3">
                        <div class="grid grid-cols-3 gap-2 text-center">
                            <div class="bg-creamCard p-3 rounded-xl border border-sandDark">
                                <span class="block text-[11px] text-espressoMuted">الوزن التقديري</span>
                                <span id="calc-grams" class="text-lg font-extrabold text-terracotta">250 جرام</span>
                            </div>
                            <div class="bg-creamCard p-3 rounded-xl border border-sandDark">
                                <span class="block text-[11px] text-espressoMuted">الطول بالأمتار</span>
                                <span id="calc-meters" class="text-lg font-extrabold text-sage">625 متر</span>
                            </div>
                            <div class="bg-creamCard p-3 rounded-xl border border-sandDark">
                                <span class="block text-[11px] text-espressoMuted">عدد البكرات (100غ)</span>
                                <span id="calc-skeins" class="text-lg font-extrabold text-espresso">3 بكرات</span>
                            </div>
                        </div>
                        <p class="text-xs text-espresso bg-creamCard/80 p-3 rounded-xl border border-gold/30">
                            <strong class="text-sage">💡 نصيحة أم يزن:</strong> احرصي دائماً على شراء بكرة إضافية من نفس رقم التشغيلة (Dye Lot) لتفادي اختلاف درجات اللون في نهاية المشروع.
                        </p>
                    </div>
                </div>
            </div>

            <!-- 3. Interactive Hook Size & Yarn Weight Reference Table -->
            <div class="bg-creamCard rounded-3xl p-6 sm:p-8 border border-sandDark shadow-sm space-y-5">
                <div class="flex flex-col sm:flex-row sm:items-center justify-between gap-2">
                    <div>
                        <h3 class="font-amiri text-2xl sm:text-3xl font-bold text-espresso">الجدول المرجعي لسُمك الخيوط ومقاسات السنارات (mm)</h3>
                        <p class="text-xs sm:text-sm text-espressoMuted">اضغطي على أي فئة لمعرفة التفاصيل والمشاريع الأنسب لها.</p>
                    </div>
                </div>

                <div class="overflow-x-auto">
                    <table class="w-full text-right border-collapse">
                        <thead>
                            <tr class="bg-sand text-espresso text-xs font-extrabold border-b border-sandDark">
                                <th class="p-3.5 rounded-tr-2xl">الرقم العالمي</th>
                                <th class="p-3.5">تصنيف الخيط</th>
                                <th class="p-3.5">أمثلة شائعة</th>
                                <th class="p-3.5">مقاس السنارة (mm)</th>
                                <th class="p-3.5 rounded-tl-2xl">أفضل الاستخدامات</th>
                            </tr>
                        </thead>
                        <tbody id="hook-table-body" class="divide-y divide-sandDark text-xs sm:text-sm"></tbody>
                    </table>
                </div>
            </div>
        </section>

        <!-- ================================================================= -->
        <!-- VIEW E: SAVED FAVORITES (المفضلة)                                 -->
        <!-- ================================================================= -->
        <section id="view-favorites" class="hidden view-animate space-y-6">
            <div class="bg-creamCard rounded-3xl p-6 sm:p-8 border border-sandDark shadow-sm">
                <h2 class="font-amiri text-3xl sm:text-4xl font-bold text-espresso">مكتبتي الخاصة والتصاميم المفضلة</h2>
                <p class="text-sm text-espressoMuted mt-1">جميع الباترونات التي قمتِ بحفظها للرجوع إليها وتطبيقها في أي وقت.</p>
            </div>

            <div id="favorites-grid" class="grid grid-cols-1 md:grid-cols-2 lg:grid-cols-3 gap-6"></div>
        </section>

    </main>

    <!-- ===================================================================== -->
    <!-- 3. PROFESSIONAL FOOTER                                                -->
    <!-- ===================================================================== -->
    <footer class="bg-espresso text-cream/90 border-t-4 border-terracotta mt-auto pb-20 lg:pb-0">
        <div class="max-w-7xl mx-auto px-4 sm:px-6 py-10">
            <div class="grid grid-cols-1 md:grid-cols-12 gap-8 items-center pb-8 border-b border-white/10">
                
                <!-- Brand & Signature -->
                <div class="md:col-span-6 space-y-3">
                    <div class="flex items-center gap-3">
                        <div class="w-11 h-11 rounded-2xl bg-terracotta/20 border border-gold/40 flex items-center justify-center text-xl">🧶</div>
                        <div>
                            <h3 class="font-amiri text-2xl font-bold text-white">غرزة وفن</h3>
                            <p class="text-xs text-gold font-bold">جميع التصاميم والشروحات التعليمية من إعداد وتصميم أم يزن</p>
                        </div>
                    </div>
                    <p class="text-xs sm:text-sm text-cream/75 leading-relaxed max-w-md">
                        منصة عربية تعليمية متخصصة في فنون الكروشيه الحديث، نهدف لنشر ثقافة الإبداع اليدوي المتقن بأسلوب مبسط يناسب الجميع.
                    </p>
                </div>

                <!-- Quick Links -->
                <div class="md:col-span-6 flex flex-wrap md:justify-end gap-3 sm:gap-4 text-xs sm:text-sm font-semibold">
                    <button onclick="navigateTo('home')" class="hover:text-gold transition">الرئيسية</button>
                    <span class="text-white/20">•</span>
                    <button onclick="navigateTo('designs')" class="hover:text-gold transition">مكتبة التصاميم</button>
                    <span class="text-white/20">•</span>
                    <button onclick="navigateTo('academy')" class="hover:text-gold transition">الأكاديمية التعليمية</button>
                    <span class="text-white/20">•</span>
                    <button onclick="navigateTo('tools')" class="hover:text-gold transition">عدّاد الغرز وحاسبة الخيوط</button>
                    <span class="text-white/20">•</span>
                    <button onclick="navigateTo('favorites')" class="hover:text-gold transition">المفضلة</button>
                </div>
            </div>

            <div class="pt-6 flex flex-col sm:flex-row items-center justify-between gap-2 text-xs text-cream/60">
                <p>© 2026 منصة <strong class="text-white">غرزة وفن</strong> — <span class="text-gold font-bold">تصميم أم يزن</span>. جميع الحقوق محفوظة.</p>
                <p>صُنع بحب وشغف لعشاق الخيط والسنارة 🪡</p>
            </div>
        </div>
    </footer>

    <!-- ===================================================================== -->
    <!-- 4. MOBILE BOTTOM NAVIGATION BAR                                       -->
    <!-- ===================================================================== -->
    <nav class="lg:hidden fixed bottom-0 inset-x-0 z-30 bg-creamCard/95 backdrop-blur-md border-t border-sandDark px-1 py-2 flex justify-around items-center shadow-2xl">
        <button onclick="navigateTo('home')" data-nav="home" class="mob-nav-btn flex flex-col items-center gap-0.5 px-2 py-1 rounded-xl text-terracotta font-bold text-[11px]">
            <span class="text-base">🏠</span>
            <span>الرئيسية</span>
        </button>
        <button onclick="navigateTo('designs')" data-nav="designs" class="mob-nav-btn flex flex-col items-center gap-0.5 px-2 py-1 rounded-xl text-espressoMuted font-semibold text-[11px]">
            <span class="text-base">🧶</span>
            <span>التصاميم</span>
        </button>
        <button onclick="navigateTo('academy')" data-nav="academy" class="mob-nav-btn flex flex-col items-center gap-0.5 px-2 py-1 rounded-xl text-espressoMuted font-semibold text-[11px]">
            <span class="text-base">🎓</span>
            <span>الأكاديمية</span>
        </button>
        <button onclick="navigateTo('tools')" data-nav="tools" class="mob-nav-btn flex flex-col items-center gap-0.5 px-2 py-1 rounded-xl text-espressoMuted font-semibold text-[11px]">
            <span class="text-base">🔢</span>
            <span>الأدوات</span>
        </button>
        <button onclick="navigateTo('favorites')" data-nav="favorites" class="mob-nav-btn flex flex-col items-center gap-0.5 px-2 py-1 rounded-xl text-espressoMuted font-semibold text-[11px]">
            <span class="text-base">❤️</span>
            <span>المفضلة</span>
        </button>
    </nav>

    <!-- ===================================================================== -->
    <!-- 5. AUTHENTICATION MODAL (تسجيل الدخول وحساب المتدرب)                  -->
    <!-- ===================================================================== -->
    <div id="auth-modal" class="hidden fixed inset-0 z-50 bg-espresso/65 backdrop-blur-sm flex items-center justify-center p-4 overflow-y-auto">
        <div class="bg-creamCard w-full max-w-lg rounded-3xl shadow-2xl border border-sandDark overflow-hidden my-auto">
            
            <!-- Modal Header -->
            <div class="bg-gradient-to-l from-sand to-goldLight p-6 border-b border-sandDark flex items-center justify-between">
                <div>
                    <span class="text-[11px] font-bold text-sage">بوابة المتدربين — تصميم أم يزن</span>
                    <h3 class="font-amiri text-2xl sm:text-3xl font-bold text-espresso">أهلاً بكِ في غرزة وفن</h3>
                </div>
                <button onclick="closeAuthModal()" class="w-9 h-9 rounded-full bg-creamCard hover:bg-terracotta hover:text-white text-espresso font-bold flex items-center justify-center transition">✕</button>
            </div>

            <div class="p-6 sm:p-8 space-y-5">
                <!-- Mode Switcher -->
                <div class="flex bg-sand p-1.5 rounded-2xl">
                    <button type="button" id="auth-tab-login" onclick="switchAuthTab('login')" class="flex-1 py-2.5 rounded-xl text-xs sm:text-sm font-bold bg-creamCard text-terracotta shadow-sm transition">
                        تسجيل الدخول
                    </button>
                    <button type="button" id="auth-tab-register" onclick="switchAuthTab('register')" class="flex-1 py-2.5 rounded-xl text-xs sm:text-sm font-bold text-espressoMuted hover:text-espresso transition">
                        إنشاء حساب جديد
                    </button>
                </div>

                <!-- Inline Validation Feedback -->
                <div id="auth-error-msg" class="hidden p-3 rounded-xl bg-red-50 border border-red-200 text-red-700 text-xs font-bold"></div>

                <!-- Auth Form -->
                <form onsubmit="submitAuthForm(event)" class="space-y-4">
                    <div id="auth-register-fields" class="hidden space-y-4">
                        <div>
                            <label class="block text-xs font-bold text-espresso mb-1">الاسم الكامل</label>
                            <input type="text" id="input-fullname" placeholder="مثال: نور الهدى" class="w-full px-4 py-3 rounded-xl bg-cream border border-sandDark focus:border-terracotta outline-none text-sm">
                        </div>
                        <div>
                            <label class="block text-xs font-bold text-espresso mb-1">مستوى الخبرة في الكروشيه</label>
                            <select id="input-level" class="w-full px-4 py-3 rounded-xl bg-cream border border-sandDark focus:border-terracotta outline-none text-sm font-semibold">
                                <option value="مبتدئة">مبتدئة (أتعلم الغرز الأساسية)</option>
                                <option value="متوسطة">متوسطة (أطبق الباترونات البسيطة)</option>
                                <option value="محترفة">محترفة (أبحث عن تقنيات متقدمة)</option>
                            </select>
                        </div>
                    </div>

                    <div>
                        <label class="block text-xs font-bold text-espresso mb-1">البريد الإلكتروني</label>
                        <input type="email" id="input-email" required placeholder="name@example.com" dir="ltr" class="w-full px-4 py-3 rounded-xl bg-cream border border-sandDark focus:border-terracotta outline-none text-sm text-right">
                    </div>

                    <div>
                        <label class="block text-xs font-bold text-espresso mb-1">كلمة المرور</label>
                        <input type="password" id="input-password" required minlength="4" placeholder="••••••" dir="ltr" class="w-full px-4 py-3 rounded-xl bg-cream border border-sandDark focus:border-terracotta outline-none text-sm text-right">
                    </div>

                    <button type="submit" id="auth-form-submit" class="w-full py-3.5 rounded-xl bg-terracotta hover:bg-terracottaDark text-white font-bold text-sm shadow-lg shadow-terracotta/25 transition">
                        دخول إلى حسابي
                    </button>
                </form>

                <!-- Divider -->
                <div class="relative flex items-center justify-center my-2">
                    <div class="border-t border-sandDark w-full"></div>
                    <span class="bg-creamCard px-3 text-xs text-espressoMuted whitespace-nowrap">أو الدخول السريع</span>
                    <div class="border-t border-sandDark w-full"></div>
                </div>

                <!-- Google Simulation & Instant Guest Login -->
                <div class="grid grid-cols-1 sm:grid-cols-2 gap-3">
                    <button type="button" onclick="loginWithGoogleDemo()" class="py-3 px-4 rounded-xl bg-white hover:bg-cream border border-sandDark text-espresso font-bold text-xs flex items-center justify-center gap-2 shadow-sm transition">
                        <svg class="w-4 h-4" viewBox="0 0 24 24">
                            <path fill="#EA4335" d="M12 5c1.6 0 3 .6 4.1 1.6l3.1-3.1C17.3 1.7 14.8 1 12 1 7.4 1 3.5 3.6 1.6 7.4l3.7 2.8C6.2 7.2 8.9 5 12 5z"/>
                            <path fill="#4285F4" d="M23.5 12.3c0-.8-.1-1.7-.2-2.5H12v4.8h6.5c-.3 1.5-1.1 2.8-2.4 3.6l3.7 2.9c2.2-2 3.7-5 3.7-8.8z"/>
                            <path fill="#FBBC05" d="M5.3 14.8c-.2-.7-.4-1.5-.4-2.3s.2-1.6.4-2.3L1.6 7.4C.6 9.4 0 11.6 0 14s.6 4.6 1.6 6.6l3.7-2.8z"/>
                            <path fill="#34A853" d="M12 23c3.2 0 6-1.1 8-3l-3.7-2.9c-1.1.7-2.5 1.2-4.3 1.2-3.1 0-5.8-2.1-6.7-5l-3.7 2.8C3.5 20.4 7.4 23 12 23z"/>
                        </svg>
                        <span>حساب جوجل</span>
                    </button>

                    <button type="button" onclick="loginAsGuest()" class="py-3 px-4 rounded-xl bg-sageLight hover:bg-sage hover:text-white text-sage border border-sage/30 font-bold text-xs flex items-center justify-center gap-1.5 transition">
                        <span>✨ الدخول الفوري كزائر</span>
                    </button>
                </div>
            </div>
        </div>
    </div>

    <!-- ===================================================================== -->
    <!-- 6. PATTERN DETAILS & INTERACTIVE CHECKLIST MODAL                      -->
    <!-- ===================================================================== -->
    <div id="pattern-modal" class="hidden fixed inset-0 z-50 bg-espresso/70 backdrop-blur-sm flex items-center justify-center p-3 sm:p-6 overflow-y-auto">
        <div class="bg-creamCard w-full max-w-4xl rounded-3xl shadow-2xl border border-sandDark overflow-hidden my-auto max-h-[92vh] flex flex-col">
            
            <!-- Top Bar -->
            <div class="px-6 py-4 bg-sand border-b border-sandDark flex items-center justify-between gap-3">
                <div class="flex flex-wrap items-center gap-2">
                    <span id="pm-category" class="px-3 py-1 rounded-full bg-terracotta/15 text-terracotta text-xs font-bold">التصنيف</span>
                    <span id="pm-difficulty" class="px-3 py-1 rounded-full bg-sageLight text-sage text-xs font-bold">المستوى</span>
                    <span class="px-3 py-1 rounded-full bg-goldLight text-espresso text-xs font-bold border border-gold/40">✨ تصميم أم يزن</span>
                </div>
                <button onclick="closePatternModal()" class="w-9 h-9 rounded-full bg-creamCard hover:bg-terracotta hover:text-white text-espresso font-bold flex items-center justify-center transition">✕</button>
            </div>

            <!-- Scrollable Content -->
            <div class="p-6 sm:p-8 overflow-y-auto space-y-6 flex-1">
                
                <!-- Header Info + Custom SVG Preview -->
                <div class="grid grid-cols-1 md:grid-cols-12 gap-6 items-center">
                    <div class="md:col-span-4 bg-cream rounded-2xl p-5 border border-sandDark flex items-center justify-center">
                        <div id="pm-svg" class="w-40 h-40"></div>
                    </div>
                    <div class="md:col-span-8 space-y-3">
                        <h3 id="pm-title" class="font-amiri text-2xl sm:text-3xl font-bold text-espresso">عنوان التصميم</h3>
                        <p id="pm-desc" class="text-sm text-espressoMuted leading-relaxed">وصف التصميم</p>
                        
                        <div class="grid grid-cols-3 gap-2.5 pt-1">
                            <div class="bg-cream p-3 rounded-xl border border-sandDark text-center">
                                <span class="block text-[11px] text-espressoMuted">الخيط المناسب</span>
                                <span id="pm-yarn" class="text-xs font-bold text-espresso">قطن</span>
                            </div>
                            <div class="bg-cream p-3 rounded-xl border border-sandDark text-center">
                                <span class="block text-[11px] text-espressoMuted">مقاس السنارة</span>
                                <span id="pm-hook" class="text-xs font-bold text-terracotta">4.0 ملم</span>
                            </div>
                            <div class="bg-cream p-3 rounded-xl border border-sandDark text-center">
                                <span class="block text-[11px] text-espressoMuted">الوقت التقريبي</span>
                                <span id="pm-time" class="text-xs font-bold text-sage">4 ساعات</span>
                            </div>
                        </div>
                    </div>
                </div>

                <!-- Materials & Abbreviations Key -->
                <div class="grid grid-cols-1 md:grid-cols-2 gap-4">
                    <div class="bg-cream p-5 rounded-2xl border border-sandDark">
                        <h4 class="font-bold text-sm text-espresso mb-2.5 flex items-center gap-2">
                            <span>🧺</span> الأدوات والمواد المطلوبة بدقة
                        </h4>
                        <ul id="pm-materials" class="text-xs sm:text-sm text-espressoMuted space-y-1.5 list-disc list-inside"></ul>
                    </div>

                    <div class="bg-sageLight/50 p-5 rounded-2xl border border-sage/25">
                        <h4 class="font-bold text-sm text-sage mb-2.5 flex items-center gap-2">
                            <span>📖</span> مفتاح اختصارات الغرز
                        </h4>
                        <div id="pm-abbreviations" class="grid grid-cols-2 gap-2 text-xs text-espresso font-medium"></div>
                    </div>
                </div>

                <!-- Designer Signature Tip Box -->
                <div class="bg-gradient-to-l from-goldLight to-sand/70 p-5 rounded-2xl border-r-4 border-terracotta shadow-sm space-y-1.5">
                    <div class="flex items-center gap-2">
                        <span class="text-lg">👑</span>
                        <h4 class="font-amiri text-xl font-bold text-espresso">نصيحة أم يزن الاحترافية لإتقان هذا التصميم</h4>
                    </div>
                    <p id="pm-designer-tip" class="text-xs sm:text-sm text-espresso/90 leading-relaxed"></p>
                </div>

                <!-- Step-by-Step Interactive Checklist -->
                <div class="space-y-3">
                    <div class="flex items-center justify-between">
                        <h4 class="font-amiri text-2xl font-bold text-espresso">الشرح التعليمي المفصل (حددي الأسطر المنجزة):</h4>
                        <span id="pm-steps-progress" class="text-xs font-bold text-sage bg-sageLight px-3 py-1 rounded-full">0 / 0 منجز</span>
                    </div>
                    <div id="pm-steps-list" class="space-y-2.5"></div>
                </div>
            </div>

            <!-- Modal Footer -->
            <div class="px-6 py-4 bg-cream border-t border-sandDark flex flex-wrap items-center justify-between gap-3">
                <button id="pm-fav-btn" onclick="toggleModalFavorite()" class="flex-1 py-3 px-5 rounded-xl bg-terracotta hover:bg-terracottaDark text-white font-bold text-xs sm:text-sm transition flex items-center justify-center gap-2">
                    <span>❤️ حفظ التصميم في المفضلة</span>
                </button>
                <button onclick="closePatternModal()" class="py-3 px-6 rounded-xl bg-creamCard border border-sandDark hover:bg-sand text-espresso font-bold text-xs sm:text-sm transition">
                    إغلاق
                </button>
            </div>
        </div>
    </div>

    <!-- ===================================================================== -->
    <!-- 7. APPLICATION DATA & INTERACTIVE LOGIC (STANDALONE + LOCALSTORAGE)   -->
    <!-- ===================================================================== -->
    <script>
        // -----------------------------------------------------------------
        // 12 HIGH-CRAFTSMANSHIP MODERN CROCHET DESIGNS (تصميم أم يزن)
        // -----------------------------------------------------------------
        const PATTERNS = [
            {
                id: 'puff-shell-shawl',
                title: 'شال مثلث فاخر بغرزة الباف والصدفة البارزة',
                category: 'shawls',
                categoryName: 'شالات وأزياء',
                difficulty: 'متوسط',
                yarn: 'خيط قطن/بامبو متدرج الألوان (800م)',
                hook: '3.5 ملم',
                time: '9 ساعات',
                featured: true,
                desc: 'شال مثلث انسيابي يجمع بين فخامة غرزة الباف المنتفخة ونعومة أقواس الصدفة المفرغة مع حواف متقنة.',
                materials: [
                    'بكرة خيط متدرج الألوان (Cake Yarn) بوزن 200 جرام / 800 متر',
                    'سنارة كروشيه مريحة مقاس 3.5 ملم',
                    'علامات غرز (2) لتحديد زاوية المنتصف',
                    'إبرة تنظيف ودبابيس لفرد القطعة (Blocking)'
                ],
                abbreviations: [
                    '<strong>س:</strong> غرزة سلسلة',
                    '<strong>ع:</strong> عمود بلفة',
                    '<strong>باف:</strong> غرزة منتفخة (4 لفات)',
                    '<strong>صدفة:</strong> 5 أعمدة في نفس الغرزة',
                    '<strong>فراغ:</strong> مسافة السلاسل'
                ],
                designerTip: 'للحفاظ على استقامة الحافة العلوية للشال المثلث دون انكماش، احرصي دائماً على إرخاء يدكِ في سلاسل الارتفاع الجانبية (4 سلاسل) ووضع علامة غرزة في زاوية المنتصف في كل سطر.',
                steps: [
                    'البداية: ابدئي بدائرة سحرية، ارتفعي 4 س (تُحسب كعمود + 1 س)، واشتغلي (3 ع، 2 س، 3 ع، 1 س، 1 ع) داخل الدائرة ثم أغلقيها.',
                    'السطر 2 (تأسيس الباف): ارتفعي 4 س، اشتغلي غرزة باف في أول فراغ، 2 س، ثم في زاوية المنتصف اشتغلي (باف، 2 س، باف)، ثم 2 س، باف في الفراغ الأخير، 1 س، 1 ع.',
                    'السطر 3 (تأسيس الصدفة): ارتفعي 4 س، اشتغلي صدفة من 5 أعمدة في الفراغ الجانبي، 1 س، وفي الزاوية اشتغلي (3 ع، 2 س، 3 ع) لتوسيع المثلث.',
                    'السطر 4 - 38 (التكرار الإبداعي): كرري التناوب بين سطر غرز الباف وسطر غرز الصدفة بحيث يزيد عدد الوحدات بمقدار وحدة واحدة في كل جانب مع كل سطر.',
                    'الحافة الملكية: أنهي الشال بسطر من أقواس (3 س، حشو) مع غرزة بيكو في رأس كل صدفة لإبراز جمال الأطراف.'
                ],
                svg: `<svg viewBox="0 0 180 160" class="w-full h-full">
                    <path d="M16 32H164L90 138L16 32Z" fill="#E8B8A6" stroke="#C86D51" stroke-width="3.5" stroke-linejoin="round"/>
                    <path d="M36 46H144L90 120L36 46Z" fill="none" stroke="#FFFDF9" stroke-width="2.5" stroke-dasharray="5 4"/>
                    <path d="M56 60H124L90 102L56 60Z" fill="none" stroke="#3D5A45" stroke-width="2.5"/>
                    <circle cx="90" cy="76" r="4" fill="#D4A373"/>
                    <circle cx="75" cy="52" r="3.5" fill="#FFFDF9"/><circle cx="105" cy="52" r="3.5" fill="#FFFDF9"/>
                    <path d="M90 138L84 150M90 138L90 152M90 138L96 150" stroke="#C86D51" stroke-width="2.5" stroke-linecap="round"/>
                </svg>`
            },
            {
                id: 'jasmine-tote',
                title: 'حقيبة توت عصرية بغرزة الياسمين ثلاثية الأبعاد',
                category: 'bags',
                categoryName: 'حقائب عصرية',
                difficulty: 'محترف',
                yarn: 'خيط مكرمية قطن مجدول (2.5 ملم)',
                hook: '4.5 ملم',
                time: '8 ساعات',
                featured: true,
                desc: 'حقيبة يد فاخرة بنسيج أزهار الياسمين السداسية المتشابكة، سميكة ومتينة لا تحتاج لبطانة مقوية.',
                materials: [
                    'بكرتان من خيط المكرمية القطني المجدول باللون الكريمي أو الترابي (400 جرام)',
                    'سنارة كروشيه رأس معدني مقاس 4.5 ملم',
                    'حلقات معدنية ذهبية (D-Rings) ومقبض جلد أو كروشيه',
                    'قفل مغناطيسي مخفي'
                ],
                abbreviations: [
                    '<strong>باف مائلة:</strong> 3 لفات تُسحب دفعة واحدة',
                    '<strong>ياسمين:</strong> تجميع 3 غرز باف في عقدة واحدة',
                    '<strong>ح:</strong> غرزة حشو',
                    '<strong>منز:</strong> غرزة منزلقة'
                ],
                designerTip: 'سر جمال غرزة الياسمين هو توحيد ارتفاع السحبة في كل لفة (حوالي 1.5 سم)، والإمساك بعقدة الخيط بإبهام اليد اليسرى قبل سحب الخيط لإغلاق النجمة بوضوح.',
                steps: [
                    'القاعدة البيضاوية: اشتغلي 28 سلسلة، واعملي حولها 4 أدوار من غرزة الحشو مع التزايد في الطرفين (3 ح في كل طرف) حتى تحصلي على قاعدة متماسكة.',
                    'الدور 1 (تأسيس الياسمين): اسحبي الخيط واشتغلي غرزة باف عمودية، أغلقيها، ثم اجمعي 3 غرز باف معاً (واحدة في القمة، واحدة في القاعدة، وواحدة في الغرزة التالية).',
                    'الدور 2 - 16 (جسم الحقيبة): استمري في بناء نجوم الياسمين السداسية بشكل حلزوني أو بأدوار مغلقة مع الحفاظ على عدد النجوم ثابتاً في كل دور.',
                    'حافة الحقيبة والمقابض: اشتغلي 3 أدوار من غرزة الحشو المعكوسة (غرزة السلطعون) على الحافة العلوية لمنحها صلابة وأناقة، ثم ثبتي المقابض.'
                ],
                svg: `<svg viewBox="0 0 180 160" class="w-full h-full">
                    <path d="M58 54C58 24 122 24 122 54" stroke="#3D5A45" stroke-width="7" stroke-linecap="round" fill="none"/>
                    <rect x="38" y="52" width="104" height="86" rx="16" fill="#F2ECE1" stroke="#C86D51" stroke-width="3.5"/>
                    <g stroke="#D4A373" stroke-width="2.5" stroke-linecap="round">
                        <path d="M65 76L75 86M75 76L65 86M70 74V88"/>
                        <path d="M105 76L115 86M115 76L105 86M110 74V88"/>
                        <path d="M85 96L95 106M95 96L85 106M90 94V108"/>
                        <path d="M65 114L75 124M75 114L65 124M70 112V126"/>
                        <path d="M105 114L115 124M115 114L105 124M110 112V126"/>
                    </g>
                    <circle cx="58" cy="54" r="4" fill="#D4A373"/><circle cx="122" cy="54" r="4" fill="#D4A373"/>
                </svg>`
            },
            {
                id: 'boho-bunny-amigurumi',
                title: 'دمية أميجرومي أرنب بوهيمي بتفاصيل متقنة',
                category: 'amigurumi',
                categoryName: 'أميجرومي',
                difficulty: 'متوسط',
                yarn: 'خيط قطن ناعم (Alize Cotton Gold)',
                hook: '2.5 ملم',
                time: '6 ساعات',
                featured: true,
                desc: 'أرنب بوهيمي ساحر بأذنين طويلتين وسترة صغيرة قابلة للخلع، مصمم بتقنية التناقص المخفي الاحترافية.',
                materials: [
                    'خيط قطن باللون البيج الدافئ لجسم الأرنب (90 جرام)',
                    'خيط قطن باللون الأخضر المريمي للسترة (35 جرام)',
                    'عيون أمان مقاس 8 ملم + حشو فايبر عالي الجودة',
                    'سنارة مقاس 2.5 ملم وإبرة تطريز'
                ],
                abbreviations: [
                    '<strong>MR:</strong> دائرة سحرية',
                    '<strong>ح:</strong> غرزة حشو (شكل X)',
                    '<strong>تز:</strong> تزايد (غرزتان في غرزة)',
                    '<strong>تن مخفي:</strong> تناقص في الحلقة الأمامية'
                ],
                designerTip: 'استخدمي غرزة الحشو على شكل حرف (X) بدلاً من (V) بسحب الخيط من أعلى السنارة لأسفلها؛ هذه التقنية تجعل غرز الأميجرومي مرصوصة كالخرز وتمنع ظهور الحشو تماماً.',
                steps: [
                    'الرأس: ابدئي بـ MR فيها 6 ح، تزايدي في كل دور بمقدار 6 غرز حتى تصلي إلى 42 ح، ثم اشتغلي 8 أدوار ثابتة.',
                    'تشكيل الخدود: اعملي 3 تزايدات متتالية على جانبي الوجه في الدور 15، ثم ابدئي بالتناقص المخفي مع تركيب العيون بين الدورين 12 و13.',
                    'الأذنان الطويلتان (×2): MR من 6 ح، تزايد لـ 18 ح، اشتغلي 14 دوراً ثابتاً ثم اثني قاعدة الأذن عند الخياطة لإعطائها انحناءة طبيعية.',
                    'الجسم والسترة البوهيمية: اشتغلي القدمين وصليهما معاً لبناء الجسم، ثم اصنعي سترة صغيرة بغرزة نصف العمود مع أزرار خشبية دقيقة.'
                ],
                svg: `<svg viewBox="0 0 180 160" class="w-full h-full">
                    <ellipse cx="74" cy="36" rx="10" ry="28" transform="rotate(-10 74 36)" fill="#DECBB7" stroke="#C8A98E" stroke-width="2.5"/>
                    <ellipse cx="106" cy="36" rx="10" ry="28" transform="rotate(10 106 36)" fill="#DECBB7" stroke="#C8A98E" stroke-width="2.5"/>
                    <ellipse cx="90" cy="116" rx="28" ry="26" fill="#3D5A45"/>
                    <circle cx="90" cy="74" r="30" fill="#E8D8C8"/>
                    <circle cx="79" cy="70" r="3.5" fill="#2C221E"/><circle cx="101" cy="70" r="3.5" fill="#2C221E"/>
                    <circle cx="73" cy="77" r="4.5" fill="#E5A396" opacity="0.7"/><circle cx="107" cy="77" r="4.5" fill="#E5A396" opacity="0.7"/>
                    <path d="M87 77L90 80L93 77" stroke="#C86D51" stroke-width="2.5" stroke-linecap="round" fill="none"/>
                    <circle cx="90" cy="108" r="2.5" fill="#D4A373"/><circle cx="90" cy="120" r="2.5" fill="#D4A373"/>
                </svg>`
            },
            {
                id: 'royal-pineapple-doily',
                title: 'مفرش طاولة دائري ملكي بغرزة الأناناس',
                category: 'decor',
                categoryName: 'ديكور منزلي',
                difficulty: 'محترف',
                yarn: 'خيط قطن مرسيريزيه رفيع (100% قطن)',
                hook: '2.0 ملم',
                time: '12 ساعة',
                featured: false,
                desc: 'تحفة فنية كلاسيكية تزين طاولة الضيافة بنقشة الأناناس المتكررة وأقواس الدانتيل الرقيقة.',
                materials: [
                    'بكرة خيط قطن مرسيريزيه أبيض ناصع أو سكري (150 جرام)',
                    'سنارة ستيل دقيقة مقاس 2.0 ملم',
                    'بخاخ نشا خفيف لتثبيت النقشة بعد الانتهاء'
                ],
                abbreviations: [
                    '<strong>ع:</strong> عمود بلفة',
                    '<strong>صدفة مقسومة:</strong> (2 ع، 2 س، 2 ع)',
                    '<strong>قوس:</strong> 3 سلاسل + حشو'
                ],
                designerTip: 'المفارش الدائرية ذات النقوش المفرغة تحتاج إلى عملية (Blocking) بالبخار والدبابيس غير القابلة للصدأ على سطح مستوٍ لتتفتح أوراق الأناناس وتظهر كاللوحة الفنية.',
                steps: [
                    'المركز: اشتغلي 8 سلاسل وأغلقيها بمنزلقة، ثم اشتغلي داخل الحلقة 24 عمود بلفة.',
                    'تأسيس الوحدات: اشتغلي 12 صدفة مقسومة حول الدائرة تفصل بين كل منها 3 سلاسل.',
                    'بناء ثمرة الأناناس: في كل صدفة اشتغلي 9 أعمدة بلفة متجاورة، ثم في الأدوار التالية تناقصي في أقواس السلاسل (8 أقواس، ثم 7، حتى قوس واحد).',
                    'التشبيك النهائي: اربطي رؤوس وحدات الأناناس بأقواس من 5 سلاسل مزينة بغرزة البيكو الثلاثية.'
                ],
                svg: `<svg viewBox="0 0 180 160" class="w-full h-full">
                    <circle cx="90" cy="80" r="62" fill="#FFFDF9" stroke="#D4A373" stroke-width="3" stroke-dasharray="4 3"/>
                    <circle cx="90" cy="80" r="46" fill="none" stroke="#C86D51" stroke-width="2" stroke-dasharray="6 4"/>
                    <circle cx="90" cy="80" r="26" fill="none" stroke="#3D5A45" stroke-width="2"/>
                    <circle cx="90" cy="80" r="10" fill="#F2ECE1" stroke="#D4A373" stroke-width="2"/>
                    <path d="M90 18V34M90 126V142M28 80H44M136 80H152M46 36L58 48M122 112L134 124M134 36L122 48M58 112L46 124" stroke="#D4A373" stroke-width="2"/>
                </svg>`
            },
            {
                id: 'modern-granny-cardigan',
                title: 'كارديغان مربعات الجراني العصري بألوان متناغمة',
                category: 'granny',
                categoryName: 'وحدات الجراني',
                difficulty: 'متوسط',
                yarn: 'خيط قطن وأكريليك ناعم (Anti-Pilling)',
                hook: '4.5 ملم',
                time: '16 ساعة',
                featured: false,
                desc: 'جاكيت صيفي/خريفي أنيق منسوج من 44 مربع جراني بألوان التراب والزيتون الدافئة مع أكمام واسعة.',
                materials: [
                    '4 ألوان متناغمة (كريمي 300غ، طيني 150غ، أخضر مريمي 150غ، ذهبي 100غ)',
                    'سنارة مقاس 4.5 ملم',
                    'أزرار خشبية طبيعية (4 أزرار)'
                ],
                abbreviations: [
                    '<strong>مجموعة جراني:</strong> 3 أعمدة بلفة في نفس الفراغ',
                    '<strong>زاوية:</strong> (3 ع، 2 س، 3 ع)',
                    '<strong>تجميع مخفي:</strong> غرزة منزلقة في الحلقة الخلفية'
                ],
                designerTip: 'للحصول على مربعات جراني مستوية تماماً دون التواء، اقلبي اتجاه العمل بعد كل سطر (وجه وظهر)؛ هذه الحيلة البسيطة تمنع ميلان المربع وتسهل خياطته لاحقاً.',
                steps: [
                    'نسج المربعات: اصنعي 44 مربع جراني من 4 أدوار بحيث يكون الدور الرابع موحداً باللون الكريمي لتوحيد المظهر العام.',
                    'توزيع الألوان: رتّبي المربعات على سطح مستوٍ قبل التجميع لضمان توزيع متوازن للألوان بين الظهر والواجهتين والأكمام.',
                    'التشبيك: وصلي المربعات بغرزة المنزلقة في الحلقة الخلفية للحصول على خط تجميع مسطح وأنيق.',
                    'حواف البليسيه: اشتغلي 6 أسطر من غرزة العمود الأمامي والخلفي حول الياقة، الأساور، والحافة السفلية.'
                ],
                svg: `<svg viewBox="0 0 180 160" class="w-full h-full">
                    <path d="M52 34H128L154 78L136 90L124 68V134H56V68L44 90L26 78L52 34Z" fill="#FAF7F2" stroke="#3D5A45" stroke-width="3.5" stroke-linejoin="round"/>
                    <line x1="90" y1="34" x2="90" y2="134" stroke="#C86D51" stroke-width="3"/>
                    <rect x="64" y="48" width="18" height="18" rx="3" fill="#C86D51" opacity="0.85"/>
                    <rect x="98" y="48" width="18" height="18" rx="3" fill="#D4A373" opacity="0.85"/>
                    <rect x="64" y="74" width="18" height="18" rx="3" fill="#3D5A45" opacity="0.85"/>
                    <rect x="98" y="74" width="18" height="18" rx="3" fill="#C86D51" opacity="0.85"/>
                    <rect x="64" y="100" width="18" height="18" rx="3" fill="#D4A373" opacity="0.85"/>
                    <rect x="98" y="100" width="18" height="18" rx="3" fill="#3D5A45" opacity="0.85"/>
                </svg>`
            },
            {
                id: 'tshirt-yarn-basket',
                title: 'سلة تنظيم من خيط الكليم بغرزة السنبلة المتماسكة',
                category: 'decor',
                categoryName: 'ديكور منزلي',
                difficulty: 'مبتدئ',
                yarn: 'خيط كليم قطن (T-Shirt Yarn)',
                hook: '7.0 ملم',
                time: 'ساعتان',
                featured: false,
                desc: 'سلة ديكور عملية ومشدودة القوام تشبه نسيج التريكو بفضل غرزة الحشو العميقة (غرزة السنبلة).',
                materials: [
                    'بكرة خيط كليم عالي الجودة بلون البيج أو الأخضر المريمي (500 جرام)',
                    'سنارة مقاس 7.0 ملم للجوانب + سنارة 6.0 ملم للقاعدة',
                    'ملصق جلدي صغير مكتوب عليه (صُنع بحب)'
                ],
                abbreviations: [
                    '<strong>سنبلة (Waistcoat):</strong> غرزة حشو في قلب حرف V',
                    '<strong>منز خفية:</strong> إغلاق السطر بسحب الحلقة للخلف'
                ],
                designerTip: 'لجعل جدران السلة تقف باستقامة تامة دون أن تميل، اشتغلي أول دور بعد القاعدة في الحلقة الخلفية مع الضلع الثالث أسفل الغرزة، ثم ابدئي بغرزة السنبلة.',
                steps: [
                    'القاعدة الدائرية: اشتغلي 6 أدوار من غرزة السنبلة مع التزايد المنتظم حتى يصبح قطر القاعدة 20 سم.',
                    'الانتقال للجوانب: اشتغلي دوراً واحداً دون تزايد في الحلقة الخلفية والضلع الخلفي لتشكيل زاوية قائمة للسلة.',
                    'جسم السلة: اشتغلي 9 أدوار من غرزة السنبلة بإدخال السنارة في منتصف حرف (V) وليس تحته.',
                    'الحافة والمقابض: اتركي 6 غرز في الجانبين مع عمل 8 سلاسل لتكوين مقابض جانبية مريحة، وأنهي بمنزلقة.'
                ],
                svg: `<svg viewBox="0 0 180 160" class="w-full h-full">
                    <path d="M40 56H140L130 128C128 136 52 136 50 128L40 56Z" fill="#D4A373" stroke="#2C221E" stroke-width="3"/>
                    <path d="M36 54C36 46 144 46 144 54C144 62 36 62 36 54Z" fill="#C86D51" stroke="#2C221E" stroke-width="2.5"/>
                    <path d="M62 76L66 84L70 76M86 76L90 84L94 76M110 76L114 84L118 76" stroke="#FFFDF9" stroke-width="2.5" stroke-linecap="round" fill="none"/>
                    <path d="M64 100L68 108L72 100M86 100L90 108L94 100M108 100L112 108L116 100" stroke="#FFFDF9" stroke-width="2.5" stroke-linecap="round" fill="none"/>
                </svg>`
            },
            {
                id: 'tapestry-cushion',
                title: 'وسادة ديكور هندسية بتقنية التابستري كروشيه',
                category: 'decor',
                categoryName: 'ديكور منزلي',
                difficulty: 'محترف',
                yarn: 'خيط قطن ناعم متوسط السُمك',
                hook: '3.5 ملم',
                time: '10 ساعات',
                featured: false,
                desc: 'غطاء وسادة فاخر بنقشة معينات هندسية متداخلة بأسلوب التابستري الذي يُخفي الخيط غير المستخدم داخل الغرز.',
                materials: [
                    'خيط قطن باللون الكريمي الأساسي (200 جرام)',
                    'خيط قطن باللون الطيني والأخضر المريمي للنمش الهندسي (150 جرام)',
                    'سنارة 3.5 ملم + حشوة وسادة مقاس 45×45 سم'
                ],
                abbreviations: [
                    '<strong>تابستري ح:</strong> غرزة حشو فوق الخيط الثاني',
                    '<strong>تبديل اللون:</strong> سحب اللون الجديد في آخر حلقتين'
                ],
                designerTip: 'عند تبديل الألوان في التابستري كروشيه، لا تسحبي الخيط المرافق بقوة حتى لا ينكمش عرض الوسادة، وقومي بتغيير اللون دائماً في الخطوة الأخيرة من الغرزة السابقة.',
                steps: [
                    'البداية: اشتغلي 75 سلسلة باللون الكريمي، وابدئي بالعمل بغرزة الحشو مع حمل الخيط الطيني داخل الغرز.',
                    'النقشة الهندسية: اتبعي الرسم البياني للمعينات بزيادة غرزتين من اللون الطيني في كل سطر حتى منتصف المعين ثم التناقص.',
                    'الوجه الخلفي: اشتغلي قطعة خلفية سادة مع فتحة أزرار أو سحاب مخفي لسهولة الغسيل.',
                    'التجميع: اجمعي الوجهين بغرزة حشو محيطية باللون الذهبي لإبراز إطار الوسادة.'
                ],
                svg: `<svg viewBox="0 0 180 160" class="w-full h-full">
                    <rect x="34" y="24" width="112" height="112" rx="18" fill="#FAF7F2" stroke="#D4A373" stroke-width="4"/>
                    <polygon points="90,40 124,80 90,120 56,80" fill="#C86D51"/>
                    <polygon points="90,56 110,80 90,104 70,80" fill="#3D5A45"/>
                    <polygon points="90,70 98,80 90,90 82,80" fill="#D4A373"/>
                </svg>`
            },
            {
                id: 'raffia-bucket-hat',
                title: 'قبعة دلو صيفية عصرية بخيط الرافيا',
                category: 'shawls',
                categoryName: 'شالات وأزياء',
                difficulty: 'مبتدئ',
                yarn: 'خيط رافيا طبيعي (Raffia Paper Yarn)',
                hook: '4.0 ملم',
                time: '4 ساعات',
                featured: false,
                desc: 'قبعة شمس أنيقة وخفيفة الوزن مصنوعة من خيط الرافيا الصديق للبيئة مع حافة مموجة تحمي من الشمس.',
                materials: [
                    'بكرة خيط رافيا طبيعي بلون القش الفاتح (150 جرام)',
                    'سنارة كروشيه مريحة مقاس 4.0 ملم',
                    'شريط قماشي مريمي للتزيين'
                ],
                abbreviations: [
                    '<strong>ح:</strong> غرزة حشو حلزونية',
                    '<strong>تز:</strong> تزايد منتظم',
                    '<strong>علامة:</strong> لتحديد بداية كل دور'
                ],
                designerTip: 'خيط الرافيا يفضل العمل به بشكل حلزوني مستمر دون إغلاق الأدوار بمنزلقة، مع تبخير القبعة برفق بعد الانتهاء لتأخذ قوامها الانسيابي الفاخر.',
                steps: [
                    'قمة القبعة: ابدئي بدائرة سحرية فيها 6 ح، وتزايدي بمقدار 6 غرز في كل دور لمدة 11 دوراً حتى يبلغ القطر 17 سم.',
                    'جوانب القبعة: اشتغلي 13 دوراً ثابتاً من غرزة الحشو دون أي تزايد لتشكيل الارتفاع.',
                    'حافة القبعة (Brim): اشتغلي دوراً من (3 ح، تز) ثم 5 أدوار ثابتة، يليها دور من (4 ح، تز) ثم 3 أدوار ثابتة.',
                    'اللمسة النهائية: أنهي الحافة بغرزة منزلقة مشدودة قليلاً للحفاظ على ثبات استدارة الحافة.'
                ],
                svg: `<svg viewBox="0 0 180 160" class="w-full h-full">
                    <path d="M52 84C52 46 68 34 90 34C112 34 128 46 128 84H52Z" fill="#E6C99E" stroke="#B89463" stroke-width="2.5"/>
                    <path d="M22 106C38 86 142 86 158 106C144 122 36 122 22 106Z" fill="#DEC092" stroke="#B89463" stroke-width="2.5"/>
                    <path d="M51 78C72 83 108 83 129 78V87C108 92 72 92 51 87V78Z" fill="#3D5A45"/>
                </svg>`
            },
            {
                id: 'monstera-coasters',
                title: 'طقم قواعد أكواب (كوسترات) ورق شجر المونستيرا',
                category: 'decor',
                categoryName: 'ديكور منزلي',
                difficulty: 'مبتدئ',
                yarn: 'خيط قطن طبيعي 100%',
                hook: '3.5 ملم',
                time: 'ساعة لكل قطعة',
                featured: false,
                desc: 'قواعد أكواب استوائية بتفاصيل أوراق المونستيرا المفرغة، مثالية لتقديم القهوة وتزيين المكتب.',
                materials: [
                    'خيط قطن باللون الأخضر الزمردي أو المريمي (100 جرام تكفي 4 قطع)',
                    'سنارة مقاس 3.5 ملم ومقص'
                ],
                abbreviations: [
                    '<strong>س:</strong> سلسلة',
                    '<strong>ح:</strong> حشو',
                    '<strong>ن ع:</strong> نصف عمود',
                    '<strong>ع:</strong> عمود بلفة',
                    '<strong>ع بلفتين:</strong> عمود بلفتين'
                ],
                designerTip: 'لإبراز فصوص ورقة المونستيرا بوضوح، استخدمي خيط قطن غير مطاطي (مثل قطن اليزا بهار) واكوي القطعة من الخلف بقطعة قماش قطنية رطبة.',
                steps: [
                    'العرق الوسطي: اشتغلي 14 سلسلة، واعملي غرز حشو ونصف عمود على جانبي السلسلة لتكوين قلب الورقة.',
                    'تشكيل الفصوص: في الدور الثاني، استخدمي سلاسل طائرة (5 س) للخروج من جسم الورقة والعودة بغرز العمود بلفة والعمود بلفتين.',
                    'التماثل الجانبي: كرري نفس عدد الفصوص في الجهة المقابلة مع تدرج الطول من القاعدة إلى قمة الورقة.',
                    'الساق: أنهي الورقة بعمل 7 سلاسل والعودة عليها بغرز منزلقة لتشكيل ساق الورقة.'
                ],
                svg: `<svg viewBox="0 0 180 160" class="w-full h-full">
                    <path d="M90 22C125 22 146 54 138 88C132 114 108 128 90 128C72 128 48 114 42 88C34 54 55 22 90 22Z" fill="#3D5A45"/>
                    <path d="M90 26V146" stroke="#E7EFE9" stroke-width="3.5" stroke-linecap="round"/>
                    <path d="M90 52L118 42M90 74L124 66M90 96L116 92" stroke="#FAF7F2" stroke-width="3" stroke-linecap="round"/>
                    <path d="M90 52L62 42M90 74L56 66M90 96L64 92" stroke="#FAF7F2" stroke-width="3" stroke-linecap="round"/>
                </svg>`
            },
            {
                id: 'wave-baby-blanket',
                title: 'بطانية أطفال ناعمة بغرزة الموجة المتدرجة',
                category: 'granny',
                categoryName: 'وحدات الجراني',
                difficulty: 'متوسط',
                yarn: 'خيط أطفال مضاد للحساسية (Baby Soft)',
                hook: '4.0 ملم',
                time: '14 ساعة',
                featured: false,
                desc: 'بطانية مريحة للمواليد بتموجات ناعمة تجمع بين الأبيض السحابي، الذهبي الدافئ، والأخضر الهادئ.',
                materials: [
                    '4 بكرات خيط أطفال فائق النعومة (400 جرام إجمالاً)',
                    'سنارة مقاس 4.0 ملم',
                    'علامات غرز لتحديد قمم وقيعان الموجات'
                ],
                abbreviations: [
                    '<strong>قمة الموجة:</strong> 3 أعمدة في غرزة واحدة',
                    '<strong>قاع الموجة:</strong> 3 أعمدة تُجمع معاً (تناقص ثلاثي)'
                ],
                designerTip: 'احرصي على أن يكون عدد سلاسل البداية من مضاعفات العدد 14 + 3 سلاسل للارتفاع؛ هذا التوازن الرياضي يضمن انتظام الموجات دون ميلان الأطراف.',
                steps: [
                    'سلسلة البداية: اشتغلي 129 سلسلة (14×9 + 3) باللون الكريمي الأساسي.',
                    'تأسيس الموجة: اشتغلي 2 ع في أول غرزة، ثم 4 ع، تناقص ثلاثي مرتين (قاع الموجة)، 4 ع، تزايد ثلاثي مرتين (قمة الموجة).',
                    'التدرج اللوني: بدّلي الألوان كل 4 أسطر (كريمي، ذهبي فاتح، أخضر مريمي) مع إخفاء الخيوط في الحافة الجانبية.',
                    'الإطار النهائي: أحيطي البطانية بإطار من غرزة الصدفة الناعمة لإخفاء نهايات الأسطر.'
                ],
                svg: `<svg viewBox="0 0 180 160" class="w-full h-full">
                    <rect x="28" y="26" width="124" height="108" rx="16" fill="#FAF7F2" stroke="#D4A373" stroke-width="3.5"/>
                    <path d="M36 52C54 38 72 66 90 52C108 38 126 66 144 52" stroke="#C86D51" stroke-width="6" stroke-linecap="round" fill="none"/>
                    <path d="M36 78C54 64 72 92 90 78C108 64 126 92 144 78" stroke="#D4A373" stroke-width="6" stroke-linecap="round" fill="none"/>
                    <path d="M36 104C54 90 72 118 90 104C108 90 126 118 144 104" stroke="#3D5A45" stroke-width="6" stroke-linecap="round" fill="none"/>
                </svg>`
            },
            {
                id: 'popcorn-crossbody-bag',
                title: 'حقيبة كروس شبابية بغرزة الفيشار (Popcorn Stitch)',
                category: 'bags',
                categoryName: 'حقائب عصرية',
                difficulty: 'متوسط',
                yarn: 'خيط قطن سميك أو قيطان رفيع',
                hook: '4.0 ملم',
                time: '5 ساعات',
                featured: false,
                desc: 'حقيبة كتف عصرية مزينة بحبات الفيشار البارزة وحزام طويل منسوج بغرزة الرومانية المتينة.',
                materials: [
                    'خيط قطن سميك باللون الطيني أو الجملي (220 جرام)',
                    'سنارة مقاس 4.0 ملم',
                    'مشبكان معدنيان للحزام + قفل كبس'
                ],
                abbreviations: [
                    '<strong>فيشار:</strong> 5 أعمدة في غرزة واحدة تُجمع من الخلف',
                    '<strong>ح:</strong> غرزة حشو'
                ],
                designerTip: 'لجعل حبات الفيشار تبرز للأمام بشكل كروي ممتلئ، أدخلي السنارة دائماً من الأمام إلى الخلف في العمود الأول من المجموعة الخماسية.',
                steps: [
                    'الوجه الأمامي والخلفي: اصنعي مستطيلين (22 × 16 سم) بالتناوب بين سطر حشو وسطر غرز فيشار متباعدة.',
                    'الشريط الجانبي: اشتغلي شريطاً بعرض 6 غرز حشو وطول 54 سم لربط الوجهين وتوفير مساحة داخلية.',
                    'الغطاء العلوي (Flap): مدّي الوجه الخلفي 10 أسطر إضافية مع التناقص التدريجي في الزوايا لتشكيل غطاء أنيق.',
                    'الحزام الروماني: انسجي حزاماً بطول 110 سم بتقنية الحبل الروماني (Romanian Cord) الذي لا يتمطط مع الاستخدام.'
                ],
                svg: `<svg viewBox="0 0 180 160" class="w-full h-full">
                    <path d="M46 66C46 22 134 22 134 66" stroke="#2C221E" stroke-width="4" stroke-dasharray="5 3" fill="none"/>
                    <rect x="42" y="64" width="96" height="72" rx="16" fill="#C86D51"/>
                    <path d="M42 74C42 66 138 66 138 74V96C138 106 42 106 42 96V74Z" fill="#AD573D"/>
                    <circle cx="66" cy="84" r="4.5" fill="#FAF7F2"/><circle cx="90" cy="86" r="4.5" fill="#FAF7F2"/><circle cx="114" cy="84" r="4.5" fill="#FAF7F2"/>
                    <circle cx="66" cy="118" r="4.5" fill="#D4A373"/><circle cx="90" cy="118" r="4.5" fill="#D4A373"/><circle cx="114" cy="118" r="4.5" fill="#D4A373"/>
                </svg>`
            },
            {
                id: 'tulip-3d-keychain',
                title: 'ميدالية زهرة التوليب ثلاثية الأبعاد',
                category: 'amigurumi',
                categoryName: 'أميجرومي',
                difficulty: 'مبتدئ',
                yarn: 'خيط قطن ناعم (بقايا خيوط)',
                hook: '3.0 ملم',
                time: '45 دقيقة',
                featured: false,
                desc: 'مشروع سريع ومبهج مثالي للمبتدئين وتوزيعات الهدايا، يتكون من برعم توليب ممتلئ وورقة خضراء.',
                materials: [
                    'بقايا خيط قطن باللون الطيني أو الوردي للزهرة (20 جرام)',
                    'بقايا خيط أخضر للساق والورقة (15 جرام)',
                    'حلقة ميدالية معدنية وقليل من الحشو'
                ],
                abbreviations: [
                    '<strong>MR:</strong> دائرة سحرية',
                    '<strong>ح:</strong> غرزة حشو',
                    '<strong>ع:</strong> عمود بلفة'
                ],
                designerTip: 'عند إغلاق فوهة زهرة التوليب الرباعية، مرّري الإبرة في المنتصف مرتين ذهاباً وإياباً ثم اعقدي الخيط وأخفيه داخل الحشو لتحصلي على بتلات متناسقة تماماً.',
                steps: [
                    'برعم التوليب: ابدئي بـ MR فيها 6 ح، تزايدي حتى 18 ح، ثم اشتغلي 8 أدوار ثابتة، واحشي البرعم بالفايبر.',
                    'تشكيل البتلات: اطوي فوهة البرعم واجمعي المنتصف بغرزتين، ثم اجمعي الطرفين المتقابلين لتكوين 4 بتلات.',
                    'الساق والورقة: اشتغلي 22 سلسلة، أضيفي ورقة رفيعة في المنتصف بغرز (ح، ن ع، 4 ع، ن ع، ح)، ثم ثبتيها في قاعدة الزهرة.'
                ],
                svg: `<svg viewBox="0 0 180 160" class="w-full h-full">
                    <circle cx="90" cy="24" r="9" stroke="#D4A373" stroke-width="3.5" fill="none"/>
                    <line x1="90" y1="33" x2="90" y2="52" stroke="#D4A373" stroke-width="3"/>
                    <path d="M90 98V142" stroke="#3D5A45" stroke-width="5" stroke-linecap="round"/>
                    <path d="M90 132C112 128 126 112 122 98C108 102 94 116 90 132Z" fill="#3D5A45"/>
                    <path d="M68 56C68 48 76 52 82 60L90 50L98 60C104 52 112 48 112 56V78C112 92 102 100 90 100C78 100 68 92 68 78V56Z" fill="#C86D51"/>
                </svg>`
            }
        ];

        // -----------------------------------------------------------------
        // 8 COMPREHENSIVE EDUCATIONAL LESSONS (الأكاديمية التعليمية)
        // -----------------------------------------------------------------
        const ACADEMY_LESSONS = [
            {
                id: 'acad-1',
                badge: 'الدرس 01',
                title: 'مسكة السنارة وعقدة البداية والسلسلة (Chain)',
                level: 'أساسيات البداية',
                summary: 'تعلمي الوضعيتين الصحيحتين لإمساك السنارة (وضعية القلم ووضعية السكين) وبناء سلسلة بداية متوازنة.',
                steps: [
                    'امسكي السنارة باليد اليمنى بالوضعية التي تريح معصمكِ، وتحكمي بشد الخيط عبر لفه حول إصبع السبابة في اليد اليسرى.',
                    'اصنعي عقدة البداية القابلة للانزلاق وأدخليها في السنارة دون شدّها بقوة.',
                    'لفّي الخيط من الخلف إلى الأمام (Yarn Over) واسحبيه من الحلقة لتكوين أول سلسلة، وكرري للحصول على ضفيرة متساوية.'
                ],
                tip: 'نصيحة أم يزن: اجعلي سلسلة البداية مرنة ومريحة؛ شد السلسلة يجعل الصف الأول مقوساً ويصعّب إدخال السنارة.',
                svg: `<svg viewBox="0 0 280 105" class="w-full h-28">
                    <rect width="280" height="105" rx="14" fill="#FAF7F2"/>
                    <ellipse cx="64" cy="52" rx="15" ry="8" stroke="#C86D51" stroke-width="4" fill="none"/>
                    <ellipse cx="92" cy="52" rx="15" ry="8" stroke="#D4A373" stroke-width="4" fill="none"/>
                    <ellipse cx="120" cy="52" rx="15" ry="8" stroke="#C86D51" stroke-width="4" fill="none"/>
                    <ellipse cx="148" cy="52" rx="15" ry="8" stroke="#D4A373" stroke-width="4" fill="none"/>
                    <ellipse cx="176" cy="52" rx="15" ry="8" stroke="#3D5A45" stroke-width="4" fill="none"/>
                    <path d="M178 52L245 22" stroke="#2C221E" stroke-width="5" stroke-linecap="round"/>
                    <text x="140" y="90" text-anchor="middle" fill="#685952" font-size="11" font-family="Cairo">حلقات السلسلة المتساوية — رمزها البيضاوي (O)</text>
                </svg>`
            },
            {
                id: 'acad-2',
                badge: 'الدرس 02',
                title: 'غرزة الحشو (Single Crochet) وأسرار استقامة الحواف',
                level: 'مبتدئ',
                summary: 'إتقان الغرزة الأساسية في الحقائب والدمى مع حل مشكلة نقصان أو زيادة الغرز في أطراف الأسطر.',
                steps: [
                    'أدخلي السنارة تحت ضلعي الغرزة (حرف V)، اسحبي الخيط ليصبح لديكِ حلقتان.',
                    'لفّي الخيط واسحبيه من الحلقتين معاً.',
                    'في نهاية السطر، ارتفعي 1 سلسلة، اقلبي العمل، وابدئي أول غرزة حشو في نفس الغرزة الأولى مباشرة.'
                ],
                tip: 'نصيحة أم يزن: ضعي علامة غرز (Stitch Marker) في أول غرزة وآخر غرزة من كل سطر حتى تعتاد عيناكِ على مكان الغرزة الأخيرة ولا تتناقص حواف مشروعكِ.',
                svg: `<svg viewBox="0 0 280 105" class="w-full h-28">
                    <rect width="280" height="105" rx="14" fill="#FAF7F2"/>
                    <line x1="35" y1="74" x2="245" y2="74" stroke="#E5DCCB" stroke-width="4" stroke-linecap="round"/>
                    <g stroke="#3D5A45" stroke-width="4" stroke-linecap="round">
                        <line x1="80" y1="32" x2="80" y2="70"/><line x1="65" y1="51" x2="95" y2="51"/>
                        <line x1="140" y1="32" x2="140" y2="70"/><line x1="125" y1="51" x2="155" y2="51"/>
                        <line x1="200" y1="32" x2="200" y2="70"/><line x1="185" y1="51" x2="215" y2="51"/>
                    </g>
                    <text x="140" y="93" text-anchor="middle" fill="#685952" font-size="11" font-family="Cairo">غرزة الحشو (sc) — رمزها في الباترون (+ أو X)</text>
                </svg>`
            },
            {
                id: 'acad-3',
                badge: 'الدرس 03',
                title: 'غرزة نصف العمود (hdc) والعمود بلفة (dc)',
                level: 'مبتدئ',
                summary: 'الفرق الدقيق بين غرزة نصف العمود الدافئة وغرزة العمود بلفة السريعة وكيفية حساب سلاسل الارتفاع.',
                steps: [
                    'نصف العمود (hdc): لفّي الخيط، أدخلي السنارة، اسحبي الخيط (3 حلقات)، ثم اسحبي الخيط من الحلقات الثلاث دفعة واحدة.',
                    'العمود بلفة (dc): لفّي الخيط، أدخلي السنارة، اسحبي الخيط (3 حلقات)، اسحبيه من أول حلقتين ثم من الحلقتين المتبقيتين.',
                    'استخدمي سلسلتين للارتفاع في نصف العمود، و3 سلاسل للارتفاع في العمود بلفة.'
                ],
                tip: 'نصيحة أم يزن: للحصول على حافة عمود بلفة خالية من الفراغات الجانبية، جربي (العمود بلفة الواقف) بدلاً من 3 سلاسل الارتفاع التقليدية.',
                svg: `<svg viewBox="0 0 280 105" class="w-full h-28">
                    <rect width="280" height="105" rx="14" fill="#FAF7F2"/>
                    <line x1="35" y1="78" x2="245" y2="78" stroke="#E5DCCB" stroke-width="4"/>
                    <g stroke="#D4A373" stroke-width="4" stroke-linecap="round">
                        <line x1="90" y1="32" x2="90" y2="74"/><line x1="75" y1="32" x2="105" y2="32"/>
                    </g>
                    <g stroke="#C86D51" stroke-width="4" stroke-linecap="round">
                        <line x1="190" y1="22" x2="190" y2="74"/><line x1="175" y1="22" x2="205" y2="22"/><line x1="182" y1="52" x2="198" y2="44"/>
                    </g>
                    <text x="90" y="95" text-anchor="middle" fill="#685952" font-size="10" font-family="Cairo">نصف عمود (T)</text>
                    <text x="190" y="95" text-anchor="middle" fill="#685952" font-size="10" font-family="Cairo">عمود بلفة</text>
                </svg>`
            },
            {
                id: 'acad-4',
                badge: 'الدرس 04',
                title: 'الدائرة السحرية (Magic Ring) وإغلاقها بإحكام',
                level: 'متوسط',
                summary: 'التقنية الذهبية لبداية القبعات، المفارش، ودمى الأميجرومي بمركز مغلق تماماً بدون أي ثقب.',
                steps: [
                    'لفّي الخيط حول إصبعي اليد اليسرى على شكل حرف (X)، وأدخلي السنارة تحت الخيط الأول لسحب الثاني.',
                    'ثبّتي الحلقة بسلسلة، ثم اشتغلي الغرز المطلوبة داخل الحلقة المزدوجة.',
                    'اسحبي طرف الخيط القصير برفق وبشكل مستقيم حتى ينغلق المركز تماماً.'
                ],
                tip: 'نصيحة أم يزن: عند العمل بخيط القطيفة (Velvet) الذي يصعب سحبه في الدائرة السحرية، استبدليها بعمل سلسلتين واشتغلي كل الغرز في السلسلة الأولى.',
                svg: `<svg viewBox="0 0 280 105" class="w-full h-28">
                    <rect width="280" height="105" rx="14" fill="#FAF7F2"/>
                    <circle cx="95" cy="50" r="26" stroke="#C86D51" stroke-width="3.5" stroke-dasharray="6 3" fill="none"/>
                    <path d="M95 76L65 92" stroke="#C86D51" stroke-width="3.5" stroke-linecap="round"/>
                    <path d="M135 50H165M158 43L165 50L158 57" stroke="#3D5A45" stroke-width="3" stroke-linecap="round"/>
                    <circle cx="205" cy="50" r="18" fill="#3D5A45"/>
                    <circle cx="205" cy="50" r="2.5" fill="#FAF7F2"/>
                    <text x="140" y="96" text-anchor="middle" fill="#685952" font-size="11" font-family="Cairo">شد طرف الخيط يغلق الدائرة بإحكام تام</text>
                </svg>`
            },
            {
                id: 'acad-5',
                badge: 'الدرس 05',
                title: 'قواعد التزايد والتناقص المخفي للأميجرومي',
                level: 'متوسط',
                summary: 'كيف تصنعين أشكالاً كروية وانحناءات انسيابية دون ظهور فراغات أو نتوءات في نسيج الدمية.',
                steps: [
                    'قاعدة الدائرة المسطحة: ابدئي بـ 6 ح، ثم 12، 18، 24، 30 (زيادة 6 غرز في كل دور).',
                    'لتجنب الشكل السداسي وظهور زوايا حادة، بدّلي مكان التزايد في الأدوار الزوجية (مثلاً: 1 ح، تز، ثم 2 ح، تز).',
                    'التناقص المخفي (Invisible Decrease): أدخلي السنارة في الحلقة الأمامية فقط للغرزة الأولى ثم الحلقة الأمامية للغرزة الثانية، واسحبي الخيط.'
                ],
                tip: 'نصيحة أم يزن: التناقص المخفي يجعل الجزء السفلي من رأس الدمية أملس تماماً ولا يترك أي فجوات يخرج منها الحشو.',
                svg: `<svg viewBox="0 0 280 105" class="w-full h-28">
                    <rect width="280" height="105" rx="14" fill="#FAF7F2"/>
                    <g stroke="#C86D51" stroke-width="3.5" stroke-linecap="round">
                        <path d="M90 72L75 34M90 72L105 34"/>
                    </g>
                    <g stroke="#3D5A45" stroke-width="3.5" stroke-linecap="round">
                        <path d="M175 72L190 34M205 72L190 34"/>
                    </g>
                    <text x="90" y="92" text-anchor="middle" fill="#685952" font-size="11" font-family="Cairo">التزايد (V)</text>
                    <text x="190" y="92" text-anchor="middle" fill="#685952" font-size="11" font-family="Cairo">التناقص المخفي (Λ)</text>
                </svg>`
            },
            {
                id: 'acad-6',
                badge: 'الدرس 06',
                title: 'الغرز البارزة: الباف، الفيشار، والصدفة',
                level: 'متقدم',
                summary: 'أضيفي بُعداً ثالثاً وملمساً فاخراً لمشاريعكِ من خلال الغرز الزخرفية المجمعة.',
                steps: [
                    'غرزة الباف (Puff): تُسحب جميع اللفات غير المكتملة في غرزة واحدة دفعة واحدة ثم تُغلق بسلسلة.',
                    'غرزة الفيشار (Popcorn): تُشتغل 5 أعمدة كاملة، ثم تُزال السنارة وتُدخل في العمود الأول لسحب الحلقة الأخيرة للأمام.',
                    'غرزة الصدفة (Shell): 5 إلى 7 أعمدة بلفة في نفس الغرزة لتشكيل مروحة مفتوحة.'
                ],
                tip: 'نصيحة أم يزن: عند عمل غرزة الباف، استخدمي أصابعكِ لتثبيت اللفات على جسم السنارة حتى تبقى متساوية الطول أثناء سحب الخيط.',
                svg: `<svg viewBox="0 0 280 105" class="w-full h-28">
                    <rect width="280" height="105" rx="14" fill="#FAF7F2"/>
                    <ellipse cx="80" cy="48" rx="14" ry="24" stroke="#C86D51" stroke-width="3" fill="none"/>
                    <ellipse cx="80" cy="48" rx="7" ry="24" stroke="#D4A373" stroke-width="3" fill="none"/>
                    <g stroke="#3D5A45" stroke-width="3" stroke-linecap="round">
                        <line x1="190" y1="72" x2="165" y2="36"/><line x1="190" y1="72" x2="178" y2="30"/>
                        <line x1="190" y1="72" x2="190" y2="28"/><line x1="190" y1="72" x2="202" y2="30"/>
                        <line x1="190" y1="72" x2="215" y2="36"/>
                    </g>
                    <text x="80" y="92" text-anchor="middle" fill="#685952" font-size="11" font-family="Cairo">غرزة الباف</text>
                    <text x="190" y="92" text-anchor="middle" fill="#685952" font-size="11" font-family="Cairo">غرزة الصدفة</text>
                </svg>`
            },
            {
                id: 'acad-7',
                badge: 'الدرس 07',
                title: 'قراءة الباترونات المرسومة والمكتوبة باحترافية',
                level: 'متوسط',
                summary: 'فك شفرة الرموز العالمية والمصطلحات الإنجليزية (US vs UK) لقراءة أي باترون عالمي بسهولة.',
                steps: [
                    'الباترون الدائري المرسوم يُقرأ من المركز للخارج عكس اتجاه عقارب الساعة.',
                    'الباترون المستقيم يُقرأ بالتناوب: السطور الفردية من اليمين لليسار، والزوجية من اليسار لليمين.',
                    'انتبهي للفرق بين المصطلح الأمريكي (sc = حشو) والبريطاني (dc = حشو).'
                ],
                tip: 'نصيحة أم يزن: الأقواس النجمية (* ... *) في الباترون المكتوب تعني تكرار الخطوات الموجودة بين النجمتين حتى نهاية السطر.',
                svg: `<svg viewBox="0 0 280 105" class="w-full h-28">
                    <rect width="280" height="105" rx="14" fill="#FAF7F2"/>
                    <rect x="45" y="20" width="190" height="58" rx="10" fill="#FFFDF9" stroke="#D4A373" stroke-width="2"/>
                    <text x="140" y="44" text-anchor="middle" fill="#2C221E" font-size="12" font-weight="bold" font-family="Cairo">* 2 ع ، 1 س ، تخطي غرزة *</text>
                    <text x="140" y="65" text-anchor="middle" fill="#3D5A45" font-size="11" font-family="Cairo">النجمتان تعنيان تكرار المجموعة لنهاية السطر</text>
                    <text x="140" y="95" text-anchor="middle" fill="#685952" font-size="11" font-family="Cairo">لغة الباترونات العالمية</text>
                </svg>`
            },
            {
                id: 'acad-8',
                badge: 'الدرس 08',
                title: 'تغيير الألوان وتنظيف الخيوط دون أثر',
                level: 'أساسي',
                summary: 'أسرار التشطيب الاحترافي (Finishing) التي تجعل قطعتكِ تبدو وكأنها من متجر أزياء راقٍ.',
                steps: [
                    'عند تغيير اللون، ابدئي الغرزة الأخيرة باللون القديم وأغلقي آخر حلقتين باللون الجديد.',
                    'لا تقصّي الخيط قصيراً أبداً؛ اتركي ذيلاً بطول 12 سم ومرريه بإبرة التنظيف في 3 اتجاهات متعاكسة داخل النسيج.',
                    'استخدمي البخار الدافئ عن بُعد لفرد الغرز وإبراز جمال القطعة النهائية.'
                ],
                tip: 'نصيحة أم يزن: التشطيب النظيف هو نصف جمال القطعة؛ خصصي 15 دقيقة في نهاية كل مشروع لإخفاء الخيوط بعناية وتثبيتها.',
                svg: `<svg viewBox="0 0 280 105" class="w-full h-28">
                    <rect width="280" height="105" rx="14" fill="#FAF7F2"/>
                    <path d="M45 52H135" stroke="#C86D51" stroke-width="6" stroke-linecap="round"/>
                    <path d="M135 52H235" stroke="#3D5A45" stroke-width="6" stroke-linecap="round"/>
                    <circle cx="135" cy="52" r="7" fill="#D4A373" stroke="#FFFDF9" stroke-width="2"/>
                    <text x="140" y="88" text-anchor="middle" fill="#685952" font-size="11" font-family="Cairo">انتقال سلس بين الألوان في آخر حلقتين من الغرزة</text>
                </svg>`
            }
        ];

        // -----------------------------------------------------------------
        // HOOK SIZE & YARN WEIGHT REFERENCE TABLE DATA
        // -----------------------------------------------------------------
        const HOOK_REFERENCE = [
            { num: '0 - Lace', name: 'دانتيل رفيع جداً', examples: 'خيوط القطن الرفيعة للمفارش', hook: '1.5 - 2.25 mm', uses: 'المفارش الملكية، الإكسسوارات الرقيقة' },
            { num: '1 - Super Fine', name: 'رفيع جداً (Fingering)', examples: 'Alize Diva / خيوط الجوارب', hook: '2.25 - 3.5 mm', uses: 'الشالات الصيفية، فواصل الكتب' },
            { num: '2 - Fine / Sport', name: 'رفيع ناعم (Sport)', examples: 'Alize Cotton Gold / YarnArt Jeans', hook: '3.0 - 4.0 mm', uses: 'دمى الأميجرومي، ملابس الأطفال' },
            { num: '3 - Light / DK', name: 'متوسط ناعم (DK)', examples: 'خيط القطن المتوسط / بامبو', hook: '3.75 - 4.5 mm', uses: 'الكارديغان، حقائب الجراني، القبعات' },
            { num: '4 - Medium', name: 'متوسط قياسي (Worsted)', examples: 'Alize Lanagold / صوف كلاسيك', hook: '4.5 - 5.5 mm', uses: 'البطانيات، الأوشحة الشتوية، الوسائد' },
            { num: '5 - Bulky', name: 'سميك (Chunky)', examples: 'خيط القطيفة (Velvet) / صوف سميك', hook: '6.0 - 8.0 mm', uses: 'الوسائد الناعمة، الدبدوب المخملي' },
            { num: '6 - Super Bulky', name: 'سميك جداً', examples: 'خيط الكليم (T-Shirt) / المكرمية 4مم', hook: '7.0 - 10.0 mm', uses: 'سلال التنظيم، السجاد الدائري، الحقائب' }
        ];

        // -----------------------------------------------------------------
        // APPLICATION STATE (PERSISTED IN LOCALSTORAGE)
        // -----------------------------------------------------------------
        const STORAGE_KEY = 'ghorza_wa_fan_um_yazan_v2';

        let appState = {
            user: null, // { name, email, level, isGuest }
            authMode: 'login',
            activeView: 'home',
            selectedCategory: 'all',
            selectedDifficulty: 'all',
            favorites: [],
            completedLessons: [],
            checkedSteps: {}, // { patternId: [0, 2, ...] }
            counter: {
                rows: 0,
                stitches: 0,
                projectName: 'شال الباف والصدفة',
                targetRows: 40
            },
            activePatternId: null,
            resetConfirmArmed: false
        };

        function loadStateFromStorage() {
            try {
                const raw = localStorage.getItem(STORAGE_KEY);
                if (raw) {
                    const parsed = JSON.parse(raw);
                    appState = {
                        ...appState,
                        ...parsed,
                        counter: { ...appState.counter, ...(parsed.counter || {}) },
                        checkedSteps: parsed.checkedSteps || {}
                    };
                }
            } catch (e) {
                console.warn('Could not load local state:', e);
            }
        }

        function saveStateToStorage() {
            try {
                const toSave = {
                    user: appState.user,
                    favorites: appState.favorites,
                    completedLessons: appState.completedLessons,
                    checkedSteps: appState.checkedSteps,
                    counter: appState.counter
                };
                localStorage.setItem(STORAGE_KEY, JSON.stringify(toSave));
            } catch (e) {
                console.warn('Could not save local state:', e);
            }
            refreshUI();
        }

        // -----------------------------------------------------------------
        // TOAST NOTIFICATIONS (REPLACES ALERT)
        // -----------------------------------------------------------------
        window.showToast = function(msg, type = 'info') {
            const container = document.getElementById('toast-container');
            const el = document.createElement('div');
            const themes = {
                success: 'bg-sage text-white border-sageDark',
                error: 'bg-red-600 text-white border-red-800',
                info: 'bg-espresso text-cream border-gold/50'
            };
            el.className = `pointer-events-auto px-4 py-3 rounded-2xl shadow-xl border text-xs sm:text-sm font-bold flex items-center justify-between gap-3 transition-all duration-300 ${themes[type] || themes.info}`;
            el.innerHTML = `<span>${msg}</span>`;
            container.appendChild(el);
            setTimeout(() => {
                el.style.opacity = '0';
                el.style.transform = 'translateY(-8px)';
                setTimeout(() => el.remove(), 300);
            }, 3200);
        };

        // -----------------------------------------------------------------
        // AUTHENTICATION MODAL & ACCOUNT LOGIC
        // -----------------------------------------------------------------
        window.openAuthModal = function(mode = 'login') {
            switchAuthTab(mode);
            document.getElementById('auth-modal').classList.remove('hidden');
        };

        window.closeAuthModal = function() {
            document.getElementById('auth-modal').classList.add('hidden');
            document.getElementById('auth-error-msg').classList.add('hidden');
        };

        window.switchAuthTab = function(mode) {
            appState.authMode = mode;
            const loginTab = document.getElementById('auth-tab-login');
            const regTab = document.getElementById('auth-tab-register');
            const regFields = document.getElementById('auth-register-fields');
            const submitBtn = document.getElementById('auth-form-submit');
            document.getElementById('auth-error-msg').classList.add('hidden');

            if (mode === 'login') {
                loginTab.className = 'flex-1 py-2.5 rounded-xl text-xs sm:text-sm font-bold bg-creamCard text-terracotta shadow-sm transition';
                regTab.className = 'flex-1 py-2.5 rounded-xl text-xs sm:text-sm font-bold text-espressoMuted hover:text-espresso transition';
                regFields.classList.add('hidden');
                submitBtn.textContent = 'دخول إلى حسابي';
            } else {
                regTab.className = 'flex-1 py-2.5 rounded-xl text-xs sm:text-sm font-bold bg-creamCard text-terracotta shadow-sm transition';
                loginTab.className = 'flex-1 py-2.5 rounded-xl text-xs sm:text-sm font-bold text-espressoMuted hover:text-espresso transition';
                regFields.classList.remove('hidden');
                submitBtn.textContent = 'إنشاء حساب متدرب جديد ✨';
            }
        };

        window.submitAuthForm = function(e) {
            e.preventDefault();
            const email = document.getElementById('input-email').value.trim();
            const password = document.getElementById('input-password').value;
            const fullName = document.getElementById('input-fullname').value.trim();
            const level = document.getElementById('input-level').value;
            const errBox = document.getElementById('auth-error-msg');

            if (!email || password.length < 4) {
                errBox.textContent = 'يرجى إدخال بريد إلكتروني صحيح وكلمة مرور لا تقل عن 4 أحرف.';
                errBox.classList.remove('hidden');
                return;
            }

            if (appState.authMode === 'register' && !fullName) {
                errBox.textContent = 'يرجى كتابة اسمكِ الكامل لإنشاء ملف المتدرب.';
                errBox.classList.remove('hidden');
                return;
            }

            const displayName = appState.authMode === 'register' ? fullName : email.split('@')[0];
            appState.user = {
                name: displayName,
                email: email,
                level: appState.authMode === 'register' ? level : 'متدربة نشطة',
                isGuest: false
            };

            saveStateToStorage();
            closeAuthModal();
            showToast(`أهلاً بكِ يا ${displayName} في منصة غرزة وفن! 🧶`, 'success');
        };

        window.loginWithGoogleDemo = function() {
            appState.user = {
                name: 'سارة (حساب جوجل)',
                email: 'sara.craft@gmail.com',
                level: 'متوسطة',
                isGuest: false
            };
            saveStateToStorage();
            closeAuthModal();
            showToast('تم تسجيل الدخول السريع بحساب جوجل بنجاح! ✨', 'success');
        };

        window.loginAsGuest = function() {
            appState.user = {
                name: 'زائرة مبدعة',
                email: 'guest@ghorzawafan.com',
                level: 'وضع الزائر',
                isGuest: true
            };
            saveStateToStorage();
            closeAuthModal();
            showToast('مرحباً بكِ كزائرة! يتم حفظ تقدمكِ تلقائياً على هذا الجهاز 🌼', 'info');
        };

        window.logoutUser = function() {
            appState.user = null;
            saveStateToStorage();
            showToast('تم تسجيل الخروج من الحساب.', 'info');
        };

        // -----------------------------------------------------------------
        // NAVIGATION BETWEEN VIEWS
        // -----------------------------------------------------------------
        window.navigateTo = function(viewName) {
            appState.activeView = viewName;

            ['home', 'designs', 'academy', 'tools', 'favorites'].forEach(v => {
                const sec = document.getElementById(`view-${v}`);
                if (sec) sec.classList.add('hidden');
            });

            const activeSec = document.getElementById(`view-${viewName}`);
            if (activeSec) {
                activeSec.classList.remove('hidden');
                activeSec.classList.remove('view-animate');
                void activeSec.offsetWidth;
                activeSec.classList.add('view-animate');
            }

            // Desktop nav highlight
            document.querySelectorAll('.nav-btn').forEach(btn => {
                if (btn.dataset.nav === viewName) {
                    btn.className = 'nav-btn px-3.5 py-2 rounded-xl text-xs xl:text-sm font-bold transition bg-creamCard text-terracotta shadow-sm flex items-center gap-1.5';
                } else {
                    btn.className = 'nav-btn px-3.5 py-2 rounded-xl text-xs xl:text-sm font-bold transition text-espressoMuted hover:text-espresso flex items-center gap-1.5';
                }
            });

            // Mobile nav highlight
            document.querySelectorAll('.mob-nav-btn').forEach(btn => {
                if (btn.dataset.nav === viewName) {
                    btn.classList.remove('text-espressoMuted', 'font-semibold');
                    btn.classList.add('text-terracotta', 'font-bold');
                } else {
                    btn.classList.remove('text-terracotta', 'font-bold');
                    btn.classList.add('text-espressoMuted', 'font-semibold');
                }
            });

            window.scrollTo({ top: 0, behavior: 'smooth' });
        };

        // -----------------------------------------------------------------
        // PATTERNS RENDERING & FILTERING
        // -----------------------------------------------------------------
        function getDifficultyBadgeStyle(diff) {
            if (diff === 'مبتدئ') return 'bg-sageLight text-sage border-sage/25';
            if (diff === 'متوسط') return 'bg-goldLight text-[#8E5B24] border-gold/40';
            return 'bg-terracotta/15 text-terracotta border-terracotta/30';
        }

        function createPatternCard(p) {
            const isFav = appState.favorites.includes(p.id);
            const checkedCount = (appState.checkedSteps[p.id] || []).length;
            const totalSteps = p.steps.length;

            return `
                <article class="bg-creamCard rounded-3xl border border-sandDark overflow-hidden flex flex-col justify-between artisan-card">
                    <div>
                        <!-- Visual Artwork Top -->
                        <div class="relative bg-cream p-6 h-52 flex items-center justify-center border-b border-sandDark/70">
                            <div class="w-40 h-40 transition-transform duration-300 hover:scale-105">
                                ${p.svg}
                            </div>

                            <!-- Category Tag -->
                            <span class="absolute top-3.5 right-3.5 px-3 py-1 rounded-full bg-creamCard/95 border border-sandDark text-[11px] font-bold text-espresso shadow-sm">
                                ${p.categoryName}
                            </span>

                            <!-- Favorite Heart Button -->
                            <button onclick="toggleFavorite('${p.id}', event)" title="حفظ في المفضلة" class="absolute top-3.5 left-3.5 w-9 h-9 rounded-full bg-creamCard border border-sandDark shadow-sm flex items-center justify-center text-base hover:scale-110 transition">
                                ${isFav ? '❤️' : '🤍'}
                            </button>

                            <!-- Progress Indicator if user started this pattern -->
                            ${checkedCount > 0 ? `
                                <span class="absolute bottom-3 right-3.5 px-2.5 py-0.5 rounded-lg bg-sage text-white text-[10px] font-bold shadow-sm">
                                    ✓ منجز ${checkedCount}/${totalSteps} خطوات
                                </span>
                            ` : ''}
                        </div>

                        <!-- Card Content -->
                        <div class="p-5 space-y-2.5">
                            <div class="flex items-center justify-between gap-2">
                                <span class="px-2.5 py-0.5 rounded-lg border text-[11px] font-bold ${getDifficultyBadgeStyle(p.difficulty)}">
                                    المستوى: ${p.difficulty}
                                </span>
                                <span class="text-[11px] text-espressoMuted font-semibold">⏱️ ${p.time}</span>
                            </div>

                            <h3 class="font-amiri text-2xl font-bold text-espresso leading-snug">${p.title}</h3>
                            <p class="text-xs text-espressoMuted leading-relaxed line-clamp-2">${p.desc}</p>

                            <div class="pt-1 flex flex-wrap gap-2 text-[11px] text-espresso/85 font-semibold">
                                <span class="bg-sand px-2.5 py-1 rounded-lg">🪝 سنارة ${p.hook}</span>
                                <span class="bg-sand px-2.5 py-1 rounded-lg truncate max-w-[175px]">🧶 ${p.yarn}</span>
                            </div>
                        </div>
                    </div>

                    <!-- Card Action Footer -->
                    <div class="px-5 pb-5 pt-3 border-t border-dashed border-sandDark flex items-center justify-between gap-2">
                        <span class="text-[11px] font-bold text-sage">تصميم أم يزن</span>
                        <button onclick="openPatternModal('${p.id}')" class="px-4 py-2.5 rounded-xl bg-terracotta hover:bg-terracottaDark text-white text-xs font-bold shadow-sm transition flex items-center gap-1.5">
                            <span>عرض الباترون والشرح التعليمي</span>
                            <span>←</span>
                        </button>
                    </div>
                </article>
            `;
        }

        window.setCategoryFilter = function(cat) {
            appState.selectedCategory = cat;
            document.querySelectorAll('.cat-btn').forEach(btn => {
                if (btn.dataset.cat === cat) {
                    btn.className = 'cat-btn whitespace-nowrap px-4 py-2 rounded-full text-xs font-bold bg-terracotta text-white shadow-sm transition';
                } else {
                    btn.className = 'cat-btn whitespace-nowrap px-4 py-2 rounded-full text-xs font-bold bg-cream text-espressoMuted border border-sandDark hover:border-terracotta transition';
                }
            });
            renderPatternsGrid();
        };

        window.setDifficultyFilter = function(diff) {
            appState.selectedDifficulty = diff;
            document.querySelectorAll('.diff-btn').forEach(btn => {
                if (btn.dataset.diff === diff) {
                    btn.className = 'diff-btn whitespace-nowrap px-3.5 py-1.5 rounded-xl text-xs font-bold bg-sage text-white transition';
                } else {
                    btn.className = 'diff-btn whitespace-nowrap px-3.5 py-1.5 rounded-xl text-xs font-bold bg-cream text-espressoMuted border border-sandDark hover:border-sage transition';
                }
            });
            renderPatternsGrid();
        };

        window.renderPatternsGrid = function() {
            const grid = document.getElementById('patterns-grid');
            const query = (document.getElementById('search-input')?.value || '').trim().toLowerCase();

            const filtered = PATTERNS.filter(p => {
                const matchCat = appState.selectedCategory === 'all' || p.category === appState.selectedCategory;
                const matchDiff = appState.selectedDifficulty === 'all' || p.difficulty === appState.selectedDifficulty;
                const matchQuery = !query ||
                    p.title.toLowerCase().includes(query) ||
                    p.desc.toLowerCase().includes(query) ||
                    p.yarn.toLowerCase().includes(query) ||
                    p.categoryName.toLowerCase().includes(query);
                return matchCat && matchDiff && matchQuery;
            });

            if (filtered.length === 0) {
                grid.innerHTML = `
                    <div class="col-span-full bg-creamCard rounded-3xl p-12 text-center border border-sandDark space-y-2">
                        <span class="text-4xl block">🧶</span>
                        <h3 class="font-amiri text-2xl font-bold text-espresso">لا توجد تصاميم مطابقة لخيارات البحث</h3>
                        <p class="text-xs text-espressoMuted">جربي تغيير التصنيف أو مستوى الصعوبة لعرض باقي تصاميم أم يزن.</p>
                    </div>
                `;
                return;
            }

            grid.innerHTML = filtered.map(createPatternCard).join('');
        };

        // -----------------------------------------------------------------
        // PATTERN DETAILS MODAL + STEP CHECKBOXES
        // -----------------------------------------------------------------
        window.openPatternModal = function(patternId) {
            const p = PATTERNS.find(item => item.id === patternId);
            if (!p) return;

            appState.activePatternId = patternId;
            document.getElementById('pm-category').textContent = p.categoryName;
            document.getElementById('pm-difficulty').textContent = `المستوى: ${p.difficulty}`;
            document.getElementById('pm-svg').innerHTML = p.svg;
            document.getElementById('pm-title').textContent = p.title;
            document.getElementById('pm-desc').textContent = p.desc;
            document.getElementById('pm-yarn').textContent = p.yarn;
            document.getElementById('pm-hook').textContent = p.hook;
            document.getElementById('pm-time').textContent = p.time;
            document.getElementById('pm-designer-tip').textContent = p.designerTip;

            document.getElementById('pm-materials').innerHTML = p.materials.map(m => `<li>${m}</li>`).join('');
            document.getElementById('pm-abbreviations').innerHTML = p.abbreviations.map(a => `<div class="bg-creamCard/80 px-2.5 py-1.5 rounded-lg border border-sage/15">${a}</div>`).join('');

            renderModalSteps(p);
            updateModalFavBtn();
            document.getElementById('pattern-modal').classList.remove('hidden');
        };

        function renderModalSteps(p) {
            const checkedIndices = appState.checkedSteps[p.id] || [];
            document.getElementById('pm-steps-progress').textContent = `${checkedIndices.length} / ${p.steps.length} منجز`;

            document.getElementById('pm-steps-list').innerHTML = p.steps.map((stepText, idx) => {
                const isChecked = checkedIndices.includes(idx);
                return `
                    <label class="cursor-pointer flex items-start gap-3.5 p-4 rounded-2xl border transition ${isChecked ? 'bg-sageLight/50 border-sage/40' : 'bg-cream border-sandDark hover:border-terracotta/40'}">
                        <input type="checkbox" ${isChecked ? 'checked' : ''} onchange="togglePatternStep('${p.id}', ${idx})" class="mt-1 w-5 h-5 accent-[#3D5A45] rounded cursor-pointer shrink-0">
                        <div class="flex-1">
                            <span class="inline-block text-[11px] font-extrabold text-terracotta mb-0.5">الخطوة ${idx + 1}</span>
                            <p class="text-xs sm:text-sm leading-relaxed ${isChecked ? 'line-through text-espressoMuted' : 'text-espresso font-medium'}">${stepText}</p>
                        </div>
                    </label>
                `;
            }).join('');
        }

        window.togglePatternStep = function(patternId, stepIdx) {
            if (!appState.checkedSteps[patternId]) {
                appState.checkedSteps[patternId] = [];
            }
            const list = appState.checkedSteps[patternId];
            const pos = list.indexOf(stepIdx);
            if (pos === -1) {
                list.push(stepIdx);
            } else {
                list.splice(pos, 1);
            }
            saveStateToStorage();
            const p = PATTERNS.find(item => item.id === patternId);
            if (p) renderModalSteps(p);
        };

        window.closePatternModal = function() {
            document.getElementById('pattern-modal').classList.add('hidden');
            appState.activePatternId = null;
        };

        window.toggleFavorite = function(patternId, event) {
            if (event) event.stopPropagation();
            const idx = appState.favorites.indexOf(patternId);
            if (idx === -1) {
                appState.favorites.push(patternId);
                showToast('تم حفظ التصميم في مفضلتكِ ❤️', 'success');
            } else {
                appState.favorites.splice(idx, 1);
                showToast('تمت إزالة التصميم من المفضلة', 'info');
            }
            saveStateToStorage();
            updateModalFavBtn();
        };

        window.toggleModalFavorite = function() {
            if (!appState.activePatternId) return;
            toggleFavorite(appState.activePatternId);
        };

        function updateModalFavBtn() {
            const btn = document.getElementById('pm-fav-btn');
            if (!btn || !appState.activePatternId) return;
            const isFav = appState.favorites.includes(appState.activePatternId);
            if (isFav) {
                btn.className = 'flex-1 py-3 px-5 rounded-xl bg-sage text-white font-bold text-xs sm:text-sm transition flex items-center justify-center gap-2';
                btn.innerHTML = '<span>✓ محفوظ في مكتبتكِ المفضلة</span>';
            } else {
                btn.className = 'flex-1 py-3 px-5 rounded-xl bg-terracotta hover:bg-terracottaDark text-white font-bold text-xs sm:text-sm transition flex items-center justify-center gap-2';
                btn.innerHTML = '<span>❤️ حفظ التصميم في المفضلة</span>';
            }
        }

        // -----------------------------------------------------------------
        // EDUCATIONAL ACADEMY RENDERING & COMPLETION TOGGLE
        // -----------------------------------------------------------------
        function renderAcademyLessons() {
            const container = document.getElementById('academy-lessons-grid');
            container.innerHTML = ACADEMY_LESSONS.map(lesson => {
                const isDone = appState.completedLessons.includes(lesson.id);
                return `
                    <div class="bg-creamCard rounded-3xl p-6 border ${isDone ? 'border-sage bg-sageLight/15' : 'border-sandDark'} shadow-sm flex flex-col justify-between space-y-4">
                        <div class="space-y-3">
                            <div class="flex items-center justify-between gap-2">
                                <span class="px-3 py-1 rounded-full bg-terracotta text-white text-xs font-extrabold">${lesson.badge}</span>
                                <span class="px-3 py-1 rounded-full bg-sand text-espresso text-xs font-bold">${lesson.level}</span>
                            </div>

                            <h3 class="font-amiri text-2xl font-bold text-espresso">${lesson.title}</h3>
                            <p class="text-xs sm:text-sm text-espressoMuted leading-relaxed">${lesson.summary}</p>

                            <!-- Diagram SVG -->
                            <div class="border border-sandDark rounded-2xl overflow-hidden">
                                ${lesson.svg}
                            </div>

                            <!-- Step List -->
                            <ol class="space-y-1.5 text-xs sm:text-sm text-espresso/90 list-decimal list-inside leading-relaxed pt-1">
                                ${lesson.steps.map(s => `<li>${s}</li>`).join('')}
                            </ol>

                            <!-- Designer Tip -->
                            <div class="bg-goldLight/80 border-r-4 border-gold p-3.5 rounded-xl text-xs text-espresso leading-relaxed">
                                <strong>👑 ${lesson.tip}</strong>
                            </div>
                        </div>

                        <div class="pt-3 border-t border-dashed border-sandDark flex justify-end">
                            <button onclick="toggleLessonDone('${lesson.id}')" class="w-full sm:w-auto px-5 py-2.5 rounded-xl text-xs font-bold transition flex items-center justify-center gap-2 ${isDone ? 'bg-sage text-white shadow-sm' : 'bg-cream hover:bg-sageLight text-espresso border border-sandDark'}">
                                <span>${isDone ? '✓ تم إكمال الدرس بنجاح' : 'تحديد الدرس كمكتمل'}</span>
                            </button>
                        </div>
                    </div>
                `;
            }).join('');
        }

        window.toggleLessonDone = function(lessonId) {
            const idx = appState.completedLessons.indexOf(lessonId);
            if (idx === -1) {
                appState.completedLessons.push(lessonId);
                showToast('رائع! تم احتساب الدرس ضمن إنجازاتكِ 🎓✨', 'success');
            } else {
                appState.completedLessons.splice(idx, 1);
                showToast('تم إلغاء تحديد الدرس كمكتمل', 'info');
            }
            saveStateToStorage();
        };

        // -----------------------------------------------------------------
        // CROCHET TOOLS: COUNTER, YARN ESTIMATOR & HOOK REFERENCE TABLE
        // -----------------------------------------------------------------
        window.changeCounter = function(field, delta) {
            const val = appState.counter[field] || 0;
            appState.counter[field] = Math.max(0, val + delta);
            saveStateToStorage();
        };

        window.updateCounterMeta = function() {
            const nameVal = document.getElementById('tool-project-name').value;
            const targetVal = parseInt(document.getElementById('tool-target-rows').value, 10) || 1;
            appState.counter.projectName = nameVal;
            appState.counter.targetRows = Math.max(1, targetVal);
            saveStateToStorage();
        };

        window.resetCounters = function() {
            const btn = document.getElementById('tool-reset-btn');
            if (!appState.resetConfirmArmed) {
                appState.resetConfirmArmed = true;
                btn.textContent = '⚠️ اضغطي مرة أخرى للتأكيد';
                btn.classList.add('bg-red-50', 'text-red-600', 'border-red-300');
                setTimeout(() => {
                    appState.resetConfirmArmed = false;
                    btn.textContent = '↺ تصفير العدادات';
                    btn.classList.remove('bg-red-50', 'text-red-600', 'border-red-300');
                }, 3000);
            } else {
                appState.resetConfirmArmed = false;
                appState.counter.rows = 0;
                appState.counter.stitches = 0;
                btn.textContent = '↺ تصفير العدادات';
                btn.classList.remove('bg-red-50', 'text-red-600', 'border-red-300');
                saveStateToStorage();
                showToast('تم تصفير عدّاد الأسطر والغرز.', 'info');
            }
        };

        window.calculateYarn = function() {
            const proj = document.getElementById('calc-project').value;
            const weight = document.getElementById('calc-weight').value;

            const baseGrams = {
                scarf: 200,
                shawl: 250,
                tote: 300,
                amigurumi: 120,
                baby_blanket: 420,
                cardigan: 650
            };

            const metersPer100g = {
                sport: 330,
                dk: 250,
                worsted: 190,
                chunky: 110
            };

            const weightMultiplier = {
                sport: 0.85,
                dk: 1.0,
                worsted: 1.2,
                chunky: 1.55
            };

            const grams = Math.round((baseGrams[proj] || 200) * (weightMultiplier[weight] || 1));
            const meters = Math.round((grams / 100) * (metersPer100g[weight] || 250));
            const skeins = Math.ceil(grams / 100);

            document.getElementById('calc-grams').textContent = `${grams} جرام`;
            document.getElementById('calc-meters').textContent = `${meters} متر`;
            document.getElementById('calc-skeins').textContent = `${skeins} ${skeins > 2 ? 'بكرات' : 'بكرة'}`;
        };

        function renderHookTable() {
            const tbody = document.getElementById('hook-table-body');
            tbody.innerHTML = HOOK_REFERENCE.map(row => `
                <tr class="hover:bg-sand/50 transition">
                    <td class="p-3.5 font-extrabold text-terracotta whitespace-nowrap" dir="ltr">${row.num}</td>
                    <td class="p-3.5 font-bold text-espresso">${row.name}</td>
                    <td class="p-3.5 text-espressoMuted">${row.examples}</td>
                    <td class="p-3.5 font-extrabold text-sage whitespace-nowrap" dir="ltr">${row.hook}</td>
                    <td class="p-3.5 text-espresso">${row.uses}</td>
                </tr>
            `).join('');
        }

        // -----------------------------------------------------------------
        // FAVORITES VIEW RENDERING
        // -----------------------------------------------------------------
        function renderFavoritesView() {
            const grid = document.getElementById('favorites-grid');
            const favPatterns = PATTERNS.filter(p => appState.favorites.includes(p.id));

            if (favPatterns.length === 0) {
                grid.innerHTML = `
                    <div class="col-span-full bg-creamCard rounded-3xl p-12 text-center border border-sandDark space-y-3">
                        <span class="text-5xl block">🧺</span>
                        <h3 class="font-amiri text-2xl font-bold text-espresso">قائمة المفضلة فارغة حالياً</h3>
                        <p class="text-sm text-espressoMuted max-w-md mx-auto">اضغطي على أيقونة القلب (🤍) في أي تصميم من تصاميم أم يزن لحفظه هنا والعودة إليه بسهولة.</p>
                        <button onclick="navigateTo('designs')" class="mt-2 px-6 py-3 rounded-2xl bg-terracotta text-white text-xs sm:text-sm font-bold shadow-md hover:bg-terracottaDark transition">
                            تصفحي مكتبة التصاميم ←
                        </button>
                    </div>
                `;
                return;
            }

            grid.innerHTML = favPatterns.map(createPatternCard).join('');
        }

        // -----------------------------------------------------------------
        // GLOBAL UI SYNCHRONIZATION
        // -----------------------------------------------------------------
        function refreshUI() {
            // 1. User Account Header State
            const loginBtn = document.getElementById('header-login-btn');
            const userPill = document.getElementById('header-user-pill');
            const heroCta = document.getElementById('hero-auth-cta');

            if (appState.user) {
                loginBtn.classList.add('hidden');
                userPill.classList.remove('hidden');
                userPill.classList.add('flex');
                document.getElementById('header-username').textContent = appState.user.name;
                document.getElementById('header-user-role').textContent = appState.user.level || 'متدربة';
                document.getElementById('header-avatar').textContent = appState.user.name.charAt(0);
                if (heroCta) heroCta.classList.add('hidden');
            } else {
                loginBtn.classList.remove('hidden');
                userPill.classList.add('hidden');
                userPill.classList.remove('flex');
                if (heroCta) heroCta.classList.remove('hidden');
            }

            // 2. Counters & Badges
            document.getElementById('nav-fav-badge').textContent = appState.favorites.length;
            document.getElementById('home-fav-stat').textContent = appState.favorites.length;
            document.getElementById('home-lessons-stat').textContent = appState.completedLessons.length;
            document.getElementById('home-row-stat').textContent = appState.counter.rows;
            document.getElementById('header-row-count').textContent = appState.counter.rows;

            // 3. Academy Progress Bar
            const pct = Math.round((appState.completedLessons.length / ACADEMY_LESSONS.length) * 100);
            document.getElementById('academy-percent-text').textContent = `${pct}%`;
            document.getElementById('academy-progress-bar').style.width = `${pct}%`;
            document.getElementById('academy-count-text').textContent = `أكملتِ ${appState.completedLessons.length} من ${ACADEMY_LESSONS.length} دروس`;

            // 4. Tools Counter Inputs & Bars
            document.getElementById('tool-rows-val').textContent = appState.counter.rows;
            document.getElementById('tool-stitches-val').textContent = appState.counter.stitches;
            const projInput = document.getElementById('tool-project-name');
            const targetInput = document.getElementById('tool-target-rows');
            if (document.activeElement !== projInput) projInput.value = appState.counter.projectName;
            if (document.activeElement !== targetInput) targetInput.value = appState.counter.targetRows;

            const target = Math.max(1, appState.counter.targetRows || 40);
            const rowPct = Math.min(100, Math.round((appState.counter.rows / target) * 100));
            document.getElementById('counter-target-label').textContent = `${appState.counter.rows} / ${target} سطر (${rowPct}%)`;
            document.getElementById('counter-target-bar').style.width = `${rowPct}%`;

            // 5. Render Dynamic Sections
            const featured = PATTERNS.filter(p => p.featured);
            document.getElementById('home-featured-grid').innerHTML = featured.map(createPatternCard).join('');
            renderPatternsGrid();
            renderAcademyLessons();
            renderFavoritesView();
        }

        // Initialize App on Load
        window.addEventListener('DOMContentLoaded', () => {
            loadStateFromStorage();
            renderHookTable();
            calculateYarn();
            refreshUI();
        });
    </script>
</body>
</html>