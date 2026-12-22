# Odyssey Design System (ODS v1.0)

> **문서 목적**: Odyssey 대중교통 길찾기 앱의 시각 언어, 컴포넌트 규격, 방어적 레이아웃 엔지니어링 규칙, 화면별 설계 청사진을 정의하는 단일 진실 공급원(Single Source of Truth)입니다.

---

## 1. 제품 정체성 및 듀얼 페르소나 원칙

Odyssey는 서로 다른 요구사항을 가진 두 명의 사용자를 동시에 만족시켜야 합니다.

### 1.1 Primary Persona — 고령자 / 어르신 대중교통 이용자
- **핵심 가치**: *"망설이지 않고 눌러, 헷갈리지 않고 타게 한다."*
- **시각 명료성**: 본문·버튼 텍스트는 WCAG AAA(명도 대비 ≥ 7:1) 수준을 목표로 하며, 얇은 회색 텍스트나 저대비 장식을 배제합니다.
- **대형 터치 영역**: 주요 이동 버튼은 `74~84dp`, 하단 분할 버튼은 `58dp`, 상단바 보조 버튼도 `42~44dp`(최소 터치 영역 확보) 이상으로 유지합니다.
- **단일 과업 원칙**: 한 화면에는 하나의 명확한 목표만 배치합니다. (홈=목적지 선택, 확인=진행 여부 확정, 경로=단계별 이동 안내)
- **예측 가능한 공간 배치**: 항상 좌측은 `뒤로`, 우측은 `홈`, 하단은 핵심 액션(CTA)으로 고정합니다.
- **감성/장식 배제**: OS마다 모양과 기준선이 달라지는 이모지 대신 기하학적이고 선명한 벡터 아이콘만 사용합니다. 단, 경로 단계 카드 헤더 앞에는 교통수단 아이콘을 넣지 않고 `원형 순번 배지 + 노선색 캡슐 + 탑승` 문구만 표시합니다.

### 1.2 Secondary Persona — 보호자 / 관리자
- **핵심 가치**: *"실수 없이 한 번에 설정하고, 상태를 즉시 파악한다."*
- **안정적 폼 밀도**: 어르신 화면보다 정돈된 정보 밀도(`14~16sp`)를 사용해 스크롤 피로를 줄이고 한 화면에서 설정 맥락을 파악할 수 있게 합니다.
- **명확한 상태 피드백**: 집 위치 및 3종의 API 키 상태를 `등록 완료`/`미등록`, `설정됨`/`미설정` 캡슐 배지로 일관되게 표현합니다.
- **즉시 오류 안내**: 위도·경도·PIN·필수 텍스트 오류는 해당 필드 바로 아래에 즉시 노출하며, 키보드가 올라올 때 입력 필드가 가려지지 않도록 `imePadding()`을 적용합니다.

---

## 2. 디자인 토큰 (Single Source of Truth)

### 2.1 Color Tokens (`OdysseyColors`)

| 토큰명 | Hex | 용도 | 대비 기준 |
| --- | --- | --- | --- |
| `Canvas` | `#F4F6F9` | 앱 기본 배경 (눈부심 완화 쿨 그레이) | `TextPrimary` 대비 16.4:1 |
| `Surface` | `#FFFFFF` | 카드, 다이얼로그, 하단 액션 바 | `TextPrimary` 대비 17.7:1 |
| `SurfaceSubtle` | `#EDF2F7` | 비활성/보조 영역, 목적지 하위 카드, 지움 키 | `TextPrimary` 대비 15.7:1 |
| `BorderSubtle` | `#DCE3EC` | 카드 외곽선, 구분선 | 장식 경계 |
| `BorderStrong` | `#94A3B8` | 아웃라인 버튼, 입력 필드 기본 테두리 | UI 경계 ≥ 3:1 |
| `BrandPrimary` | `#0F4C81` | 상단바, 브랜드 헤더, 주요 목적지 버튼 | 흰색 대비 8.9:1 (AAA) |
| `BrandPrimaryDark` | `#0A355C` | 보조 강조, `다른 경로` 버튼 | 흰색 대비 12.6:1 (AAA) |
| `BrandPrimaryContainer` | `#E6F0FA` | 경로 번호 배지, 순번 원형 배지 배경 | `BrandPrimary` 대비 7.7:1 (AAA) |
| `HomeGreen` | `#166534` | `집으로 가기`, `홈`, `처음으로`, `저장` | 흰색 대비 7.1:1 (AAA) |
| `HomeGreenContainer` | `#E8F5EC` | 성공 상태 배지, 실시간 도착 카드 배경 | `HomeGreenText` 대비 8.2:1 (AAA) |
| `HomeGreenBorder` | `#86EFAC` | 실시간 도착 카드 테두리 | 상태 구분 보조 |
| `HomeGreenText` | `#14532D` | 실시간 도착 강조 텍스트 | `HomeGreenContainer` 대비 8.2:1 |
| `DangerRed` | `#C62828` | 오류 문구, 삭제, 미등록/미설정 배지 텍스트 | 흰색 대비 5.8:1 (AA+) |
| `DangerRedContainer` | `#FEECEC` | 미등록/미설정 배지, 오류 아이콘 배경 | `DangerRed` 대비 5.1:1 |
| `WarningAmber` | `#B45309` | 오래된 실시간 정보(Stale) 경고 텍스트 | 흰색 대비 5.0:1 |
| `WarningAmberContainer` | `#FEF3C7` | Stale 안내 카드 배경 | `WarningAmber` 대비 4.5:1 |
| `WarningAmberBorder` | `#FCD34D` | Stale 안내 카드 테두리 | 상태 구분 보조 |
| `TextPrimary` | `#111827` | 핵심 제목, 정류장/역명, 주요 값 | `Surface` 대비 17.7:1 (AAA) |
| `TextSecondary` | `#475569` | 보조 설명, 도보/환승 요약, 섹션 라벨 | `Surface` 대비 7.6:1 (AAA) |
| `TextTertiary` | `#64748B` | 플레이스홀더, 좌표 메타, 비강조 캡션 | `Surface` 대비 4.8:1 (AA) |
| `TextOnDark` | `#FFFFFF` | 진한 브랜드/그린/노선색 배지 위 텍스트 | ≥ 4.5:1 보장 |

### 2.2 Official Transit Colors (`OdysseyTransitColors`)

흰색 텍스트 가독성(대비 ≥ 4.5:1)을 보장하도록 노랑·베이지·주황 계열은 명도를 보정했습니다.

| 분류 | 노선/유형 | Hex | 비고 |
| --- | --- | --- | --- |
| 버스 | 간선 (`11`) | `#2563EB` | 파랑 |
| 버스 | 지선 (`12`) | `#16A34A` | 초록 |
| 버스 | 순환 (`13`) | `#B47B00` | 흰색 대비 보정 옐로우 브라운 |
| 버스 | 광역/직행 (`14,4,6,15`) | `#DC2626` | 빨강 |
| 버스 | 마을 (`3`) | `#65A30D` | 연두 |
| 지하철 | 1호선 (`1`) | `#0052A4` | 남청 |
| 지하철 | 2호선 (`2`) | `#00A84D` | 초록 |
| 지하철 | 3호선 (`3`) | `#D96A0B` | 대비 보정 주황 |
| 지하철 | 4호선 (`4`) | `#0082B3` | 대비 보정 하늘 |
| 지하철 | 5호선 (`5`) | `#8A5CA0` | 보라 |
| 지하철 | 6호선 (`6`) | `#B5651D` | 황토 |
| 지하철 | 7호선 (`7`) | `#687300` | 올리브 |
| 지하철 | 8호선 (`8`) | `#D4145A` | 자주 |
| 지하철 | 9호선 (`9`) | `#8D7E5C` | 대비 보정 골드 베이지 |
| 지하철 | 공항철도 (`101`) | `#007FB8` | 청록 블루 |
| 지하철 | 신분당선 (`102`) | `#C8102E` | 진홍 |
| 지하철 | 경의중앙선 (`104`) | `#2E8B70` | 대비 보정 옥색 |
| 지하철 | 수인분당선 (`109,116`) | `#D98200` | 대비 보정 앰버 |
| 지하철 | 신림선 (`117`) | `#4B79B8` | 슬레이트 블루 |

### 2.3 Typography Scale (`OdysseyTypography`)

**핵심 규칙**: 모든 텍스트 스타일은 `fontSize`와 **1.3~1.35배 `lineHeight`**를 함께 선언합니다. 화면 코드에서 `.copy(fontSize = ...)`로 크기만 단독 덮어쓰는 행위는 금지합니다(Material3 내부 컴포넌트의 줄간격·라벨 크기 왜곡 방지).

| Role | Size / LineHeight | Weight | 주요 사용처 |
| --- | --- | --- | --- |
| `displayLarge` | `30sp / 38sp` | Bold | 확인 화면 목적지명, 주요 상태 타이틀 |
| `headlineMedium` | `24sp / 32sp` | ExtraBold | 홈 브랜드 헤더, 경로 총 소요시간 |
| `headlineSmall` | `21sp / 28sp` | Bold | PIN 안내 제목, 섹션 대제목 |
| `titleLarge` | `20sp / 27sp` | Bold | 어르신 주요 버튼, 단계 카드 헤더 |
| `titleMedium` | `18sp / 24sp` | Bold | 상단바 제목, 정류장/역명, 도착시간 강조 |
| `titleSmall` | `16sp / 22sp` | SemiBold | 관리자 카드 헤더, 중간 강조 |
| `bodyLarge` | `16sp / 23sp` | Medium | 요약 정보, 안내 본문, 입력값 |
| `bodyMedium` | `14sp / 20sp` | Normal | 보조 설명, 실시간 부가 정보, 빈 상태 |
| `bodySmall` | `13sp / 18sp` | Normal | 좌표 메타, 기술/안내 캡션 |
| `labelLarge` | `15sp / 20sp` | Bold | 컴팩트 버튼, 섹션 소제목, 하단 탭 |
| `labelMedium` | `13sp / 18sp` | Bold | 상태 캡슐 배지, 경로 번호 배지 |
| `labelSmall` | `12sp / 16sp` | SemiBold | `탑승 정류장`/`하차역` 미니 라벨 |

### 2.4 Spacing, Radius & Touch Targets (`Dimens.kt`)

- **4dp Grid Spacing (`OdysseySpacing`)**: `Xxs = 4dp`, `Xs = 8dp`, `Sm = 12dp`, `Md = 16dp`, `Lg = 20dp`, `Xl = 24dp`, `Xxl = 32dp`
- **Corner Radius (`OdysseyRadius`)**: `Sm = 8dp`(버튼·노선 배지·내부 안내 박스), `Md = 12dp`(중형 카드·서브 카드), `Lg = 16dp`(메인 카드·대형 CTA 버튼), `Pill = 999dp`(상태 캡슐·순번 원형)
- **Elevation**: 카드 `1dp` + `1dp BorderSubtle` 테두리, 상단바 `2dp`, 하단 액션 바 `4dp`(상단 `BorderSubtle` 구분선 포함)
- **Size Tokens (`OdysseySizes`)**:
  - `MinTouchTarget = 48dp`
  - `TopBarHeight = 60dp`
  - `TopBarButtonHeight = 42dp`, `TopBarButtonMinWidth = 76dp`
  - `SeniorButtonMinHeight = 74dp`
  - `SeniorHeroButtonMinHeight = 84dp`
  - `BottomBarButtonHeight = 58dp`
  - `PinKeyHeight = 64dp`
  - `CompactButtonMinHeight = 40dp`

---

## 3. 아이콘 시스템 규칙 (`OdysseyIcons`)

- **UI 크롬**: 뒤로, 홈, 새로고침, 추가, 수정, 삭제, 순서 이동(▲▼), 잠금, 위치, 경고, 정보, 저장, 지움, 경로 전환, API 키, 통계 아이콘은 모두 **단색 벡터 `ImageVector` (`OdysseyIcons`)**만 사용합니다.
- **이모지 금지**: `🏠`, `🔄`, `⚠️`, `🟢`, `⚪`, `💾`, `🔒`, `📍`, `🚌`, `🚇`, `🌐`, `📊`, `➕` 등 플랫폼마다 크기·색상·정렬이 달라지는 이모지는 UI에서 사용하지 않습니다.
- **경로 단계 카드 예외**: `StepCard` 제목 앞에는 교통수단 아이콘을 두지 않고 `원형 순번 배지(1, 2, 3)` → `노선색 배지` → `탑승` 텍스트 순으로만 배치합니다.

---

## 4. 방어적 레이아웃 엔지니어링 규칙

`360~411dp` 스마트폰 폭과 `font_scale = 1.1~1.3` 환경에서 텍스트 겹침·세로 찌그러짐·버튼 잘림을 원천 차단하기 위해 아래 규칙을 강제합니다.

1. **가로 `Row` 압축 방지**: 텍스트와 배지/버튼이 함께 놓인 `Row`에서는 반드시 주 텍스트에 `Modifier.weight(1f)` + `maxLines` + `TextOverflow.Ellipsis`를 부여하고, 우측 배지/버튼 텍스트에는 `maxLines = 1, softWrap = false`를 지정합니다.
2. **2단 카드 분리 규칙**: 한 `Row`에 **3개 이상의 텍스트/버튼 요소**를 동시에 넣지 않습니다. (예: 경로 요약 카드는 1단=`총 소요시간 + 경로 번호 배지`, 2단=`도보·환승 + 실시간 갱신 버튼`으로 분리)
3. **고정 높이 금지**: 텍스트가 담긴 버튼 및 카드에는 고정 `height()` 대신 `heightIn(min = ...)`과 수직 패딩을 사용하여 글꼴 확대 시 잘리지 않게 합니다.
4. **짧은 라벨 + Placeholder**: 2단 `OutlinedTextField`의 `label`은 2~4자 이내(`위도`, `경도`, `새 PIN`, `새 PIN 확인`)로 짧게 유지하고 예시는 `placeholder`에 둡니다.
5. **스크롤 및 IME 안전성**: 모든 입력 폼 화면(`AdminScreen`)과 다이얼로그에는 `verticalScroll(rememberScrollState())`와 `imePadding()`을 적용합니다.
6. **Edge-to-Edge 안전 영역**: `MainActivity`에서 상태바 색상을 `BrandPrimary`로 통일하고 아이콘을 밝게 설정하며, 루트 `Surface`에 `safeDrawingPadding()`을 적용해 전면 카메라·노치·내비게이션 바와 겹치지 않게 합니다.
7. **기술 오류 비노출**: 네트워크/파싱 예외 메시지(`CLEARTEXT...`, HTTP 코드, stack trace 등)는 어르신 화면에 절대 노출하지 않고 짧은 한국어 문구로 치환합니다.

---

## 5. 공통 컴포넌트 해부 (Component Anatomy)

- **`TopBar`**: `BrandPrimary` 배경(`heightIn(min = 60dp)`). 좌측 `뒤로`(흰색 표면, `ArrowBack` + `"뒤로"`), 중앙/좌측 제목(`titleMedium`, `weight(1f)`), 우측 `홈`(`HomeGreen`, `Home` + `"홈"`). 두 버튼의 높이(`42dp`)와 최소 너비(`76dp`)를 100% 동일하게 고정합니다.
- **`BigButton`**: 둥근 모서리(`16dp`), 그림자(`2dp`), 2초 중복 클릭 방지(debounce) 내장. 선택적으로 `leadingIcon`, `subtitle`, `trailingIcon`을 지원해 홈 히어로 버튼과 목적지 카드를 통일된 규격으로 렌더링합니다.
- **`OdysseyCard`**: `Surface` 배경, `16dp` radius, `1dp BorderSubtle` 테두리, `1dp` elevation, `16dp` 내부 패딩.
- **`OdysseyStatusBadge`**: `Success` / `Danger` / `Info` / `Warning` / `Neutral` 5종 캡슐 배지 (`labelMedium`, `maxLines = 1, softWrap = false`).
- **`OdysseySectionHeader`**: 좌측 `20dp` 아이콘 + `weight(1f)` 제목(`titleSmall`) + 우측 `OdysseyStatusBadge` (선택).
- **`OdysseyOutlinedActionButton`**: 컴팩트 보조 액션 버튼 (`heightIn(min = 38dp)`, `BorderStrong` 테두리, `labelLarge`, 아이콘+텍스트 수평 중앙 정렬).

---

## 6. 화면별 설계 청사진 (Screen-by-Screen Blueprint)

### 6.1 HomeScreen (메인 화면)
- **상단 헤더**: `BrandPrimary` 풀-폭 헤더 바 (`Odyssey 길찾기` + 부제 `쉽고 빠른 대중교통 안내`). 5회 연속 탭 시 보호자 PIN 인증 화면 진입.
- **히어로 액션**: `집으로 가기` (`HomeGreen`, `84dp` 이상, 좌측 원형 홈 배지, 부제 `현재 위치에서 우리 집으로`, 우측 `>` 화살표).
- **목적지 섹션**: `"자주 가는 곳"` 섹션 라벨 + 등록된 고정 목적지 카드 버튼(`BrandPrimary`, `74dp` 이상, 표시명 + 상세명 부제).
- **빈 상태**: `OdysseyCard` 안에 안내 아이콘과 2~3줄 짧은 안내 문구 표시.

### 6.2 ConfirmScreen (출발 확인 화면)
- **구조**: `TopBar("목적지 확인")` + 중앙 `OdysseyCard`(위치 아이콘 배지 + 받침 보정 목적지명 `withRoParticle` + `"길 안내를 시작할까요?"`) + 하단 CTA(`"네, 길 찾기"` `HomeGreen` `76dp` + `"아니오, 돌아가기"` 아웃라인 `60dp`).

### 6.3 RouteScreen (경로 안내 화면)
- **Loading**: `Canvas` 배경 위 중앙 `OdysseyCard` + 프로그레스 인디케이터 + 취소 버튼.
- **Error**: `TopBar` + 중앙 `OdysseyCard`(경고 배지 + 명확한 한글 안내) + 상황별 해결 버튼(권한 허용 / 다시 확인 / 보호자 설정 열기 / 다시 시도) + `처음으로`.
- **Success**:
  1. **상단 요약 카드 (2단 분리)**:
     - 1단: `총 약 N분` (`headlineMedium`, `weight(1f)`) + `경로 X/Y` 캡슐 배지
     - 구분선 (`BorderSubtle`)
     - 2단: `도보 Nm · 환승 M회` (`bodyLarge`, `weight(1f)`) + `실시간 갱신` 컴팩트 아웃라인 버튼
  2. **단계 리스트 (`LazyColumn`)**:
     - 도보: `[1] 도보 N분 (Nm)` + 보조 구간 텍스트
     - 버스/지하철: `[2] [노선색 배지] 탑승` + 좌측 노선색 타임라인 레일(● ─ ○) + 우측 `탑승 정류장/역`, `RealtimeArrivalCard`(Available/Loading/Stale/Fallback), `↓ +N개 정류장/역`, `하차 정류장/역`
  3. **하단 고정 액션 바**: 상단 `BorderSubtle` 경계 `Surface`, 50:50 분할(`다른 경로` `BrandPrimaryDark` / `처음으로` `HomeGreen`, `heightIn(min = 58dp)`).

### 6.4 PinInputScreen (보호자 인증 화면)
- **상단**: `TopBar("보호자 인증", onBackClick = onCancel, onHomeClick = null)`.
- **중앙**: 잠금 아이콘 원형 배지 + `"PIN 4자리를 입력하세요"` + 48dp 원형 슬롯 4개(입력 시 채워진 `BrandPrimary` 도트) + 고정 높이 오류 문구 슬롯(레이아웃 점프 방지).
- **키패드**: 3×4 그리드(`64dp` 높이, 숫자 키 `Surface` + `1dp BorderSubtle`, 좌측 하단 지움 키 `SurfaceSubtle` + `Backspace` 아이콘 + `"지움"`).

### 6.5 AdminScreen (보호자 설정 화면)
- **상단**: `TopBar("보호자 설정")`.
- **본문 (`verticalScroll` + `imePadding`)**:
  1. 집 위치 설정 (`등록 완료`/`미등록` 배지, 주소, 2단 위도/경도)
  2. 고정 목적지 `N/6` (하위 `SurfaceSubtle` 카드 + ▲▼/수정/삭제 + 전체 폭 `새 목적지 추가` 버튼)
  3. ODsay 경로탐색 키 (필수, `설정됨`/`미설정` 배지)
  4. 실시간 버스 인증키 (선택, `설정됨`/`미설정` 배지)
  5. 실시간 지하철 인증키 (선택, `설정됨`/`미설정` 배지)
  6. 비밀번호(PIN) 변경 (`새 PIN`, `새 PIN 확인`)
  7. API 사용 통계 (좌우 정렬 한 줄 요약)
  8. `설정 저장하기` (`HomeGreen`, `60dp`)
- **목적지 추가/수정 Dialog**: `verticalScroll` 적용, 짧은 라벨, 명확한 저장/취소 버튼.

---

## 7. 접근성 및 실기기 검수 체크리스트

- [ ] 상단바/상태바가 전면 카메라·노치·하단 내비게이션 바를 침범하지 않는가?
- [ ] `411dp` 이하 폭 + `font_scale = 1.1`에서 세로 찌그러짐·텍스트 겹침·잘림이 없는가?
- [ ] 모든 주요 버튼이 한 번에 읽기 쉽고 터치하기 충분한 크기인가?
- [ ] `뒤로` 버튼과 `홈` 버튼의 크기 및 수직 중앙 정렬이 완전히 동일한가?
- [ ] 실시간 오류 상황에서 영문 기술 에러(`CLEARTEXT`, HTTP 코드 등)가 노출되지 않는가?
- [ ] 모든 UI 크롬에서 OS 의존 이모지 없이 `OdysseyIcons` 벡터 아이콘이 일관되게 표시되는가?
