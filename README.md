# GameVault

모바일 응용 소프트웨어 기말 프로젝트

## 제출 정보

학번 : 242122

이름 : 박진현

프로젝트명 : GameVault

주제 : Steam 스타일 인디 게임 마켓 앱

---

## 앱 기획 및 테마 설명

### 앱 이름

GameVault

### 앱 테마

Steam 스타일의 인디 게임 정보 조회 애플리케이션

### 기획 의도

기존 BookMarket 예제를 게임 주제로 변경하여 개발하였다.

사용자가 다양한 인디 게임의 정보를 확인할 수 있도록 구성하였으며, RecyclerView, Intent, Navigation Drawer, SharedPreferences 등 Android 애플리케이션의 핵심 기능을 학습하고 적용하는 것을 목표로 하였다.

실제 결제나 로그인 기능은 제외하고 게임 정보 탐색 기능에 집중하였다.

---

## 주요 Activity 및 역할

### SplashActivity

앱 실행 시 가장 먼저 표시되는 화면이다.

앱 로고와 태그라인을 표시한 후 약 2.5초 뒤 MainActivity로 자동 이동한다.

### MainActivity

앱의 홈 화면이다.

환영 문구와 최근 본 게임 정보를 표시하며 Navigation Drawer와 Toolbar Option Menu를 제공한다.

### GameListActivity

RecyclerView와 MaterialCardView를 사용하여 게임 목록을 표시한다.

현재 총 6개의 게임 데이터를 제공한다.

### GameDetailActivity

사용자가 선택한 게임의 상세 정보를 표시한다.

Intent를 통해 전달받은 게임 제목을 기준으로 데이터를 조회한다.

또한 SharedPreferences에 최근 본 게임 정보를 저장한다.

### AboutActivity

앱 이름, 버전, 개발자 정보 및 프로젝트 설명을 제공한다.

---

## 프로젝트 구조

app/src/main/java/com/example/gamevault/

activities/

* SplashActivity.kt
* MainActivity.kt
* GameListActivity.kt
* GameDetailActivity.kt
* AboutActivity.kt

adapter/

* GameAdapter.kt

model/

* Game.kt
* GameData.kt

util/

* PreferenceManager.kt
* DrawerNavigationHelper.kt

---

## 구현 기능

### 필수 기능

* Splash Screen
* Main Screen
* RecyclerView
* CardView
* Intent 데이터 전달
* Toolbar Option Menu
* Activity 화면 전환
* ViewBinding

### 가산점 기능

* Navigation Drawer
* SharedPreferences
* AlertDialog

---

## 실행 방법

1. 깃허브에서 코드를 클론한다
2. Android Studio에서 프로젝트를 연다.
3. Gradle Sync가 완료될 때까지 기다린다.
4. Android Emulator 또는 실제 기기를 연결한다.
5. Run 버튼을 눌러 실행한다.

---

## AI 사용 내역

### 사용 여부

사용

### 사용 도구

* ChatGPT
* Cursor

### 사용 목적

* 프로젝트 구조 검토
* UI 디자인 검토
* Toolbar Option Menu 구현 보조
* RecyclerView 구조 검토
* 코드 리팩토링 아이디어 검토
* KDoc 주석 작성 보조
* 발표 자료 작성 보조

AI가 생성한 내용을 그대로 사용하지 않고 직접 검토 및 수정 후 프로젝트에 반영하였다.

---

## 참고 사항

* 인터넷 연결이 필요하지 않다.
* 로그인 및 회원가입 기능은 구현하지 않았다.
* 결제 기능은 구현하지 않았다.
* 다운로드 기능은 구현하지 않았다.
* 모든 게임 데이터는 앱 내부 더미 데이터로 구성되어 있다.
* SharedPreferences를 이용하여 최근 본 게임 정보를 저장한다.
* Toolbar Option Menu를 통해 앱 정보 Dialog와 버전 정보 Toast를 확인할 수 있다.

---

## 개발 소감

RecyclerView, Intent, Navigation Drawer, SharedPreferences를 하나의 앱으로 연결하면서 Android 애플리케이션의 기본 구조와 데이터 흐름을 이해할 수 있었다.

RecyclerView Adapter와 ViewBinding을 활용하여 데이터를 UI에 표시하는 방법을 학습하였고, Activity 간 데이터 전달과 사용자 정보 저장 기능을 직접 구현해 볼 수 있었다.

또한 BookMarket 예제를 그대로 구현하는 것이 아니라 게임 주제로 변경하여 데이터와 UI를 직접 설계하면서 나만의 애플리케이션을 완성할 수 있었다.
