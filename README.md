# GameVault

Steam 스타일의 인디 게임 마켓 Android 앱입니다. 게임 정보를 조회하는 쇼핑몰 형태의 앱이며, 실제 결제·로그인·다운로드 기능은 포함하지 않습니다.

## 주요 기능

- **Splash 화면**: 앱 로고와 이름 표시 후 2~3초 뒤 메인 화면으로 이동
- **홈 화면**: 환영 메시지 및 SharedPreferences에 저장된 최근 본 게임 표시
- **게임 목록**: RecyclerView + CardView로 6개 게임 목록 표시
- **게임 상세**: Intent로 전달받은 게임 정보 표시 및 최근 본 게임 저장
- **About 화면**: 앱 이름, 버전, 제작자, 프로젝트 설명
- **Navigation Drawer**: Home / Games / About / Exit 메뉴
- **Exit AlertDialog**: 앱 종료 확인 다이얼로그

## 화면 구성

| 화면 | Activity | 설명 |
|------|----------|------|
| Splash | SplashActivity | 앱 시작 화면 |
| Home | MainActivity | 홈 + Navigation Drawer |
| Games | GameListActivity | 게임 목록 (RecyclerView) |
| Detail | GameDetailActivity | 게임 상세 정보 |
| About | AboutActivity | 앱 정보 |

## 실행 방법

1. Android Studio에서 프로젝트를 엽니다.
2. `minSdk 26`, `targetSdk 36` 에뮬레이터 또는 실제 기기를 연결합니다.
3. Run 버튼(▶)을 눌러 앱을 실행합니다.

```bash
./gradlew assembleDebug
```

## 사용 기술

- **Language**: Kotlin
- **UI**: ConstraintLayout, Material Design 3, ViewBinding
- **Components**: RecyclerView, CardView, Toolbar, Navigation Drawer, SharedPreferences, AlertDialog, Intent
- **Architecture**: Activity 기반 단순 구조

## 프로젝트 구조

```
app/src/main/java/com/example/gamevault/
├── activities/
│   ├── SplashActivity.kt
│   ├── MainActivity.kt
│   ├── GameListActivity.kt
│   ├── GameDetailActivity.kt
│   └── AboutActivity.kt
├── adapter/
│   └── GameAdapter.kt
├── model/
│   ├── Game.kt
│   └── GameData.kt
└── util/
    ├── PreferenceManager.kt
    └── DrawerNavigationHelper.kt
```

## AI 사용 내역

**AI Assistance**

- ChatGPT
- Cursor

**Used for**

- Code structure
- UI design
- Refactoring support

## 시연 순서

1. Splash 실행
2. MainActivity 확인
3. Navigation Drawer 열기
4. Games 이동
5. RecyclerView 확인
6. 게임 선택 → Detail 확인
7. MainActivity 복귀 → 최근 본 게임 표시 확인
8. Drawer → Exit → AlertDialog 시연
