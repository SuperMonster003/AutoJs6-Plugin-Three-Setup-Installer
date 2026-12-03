3-Setup Installer 用於安裝, 更新, 檢查與解除安裝 Android 應用程式. 可以從它的首頁, AutoJs6 的安裝操作與腳本, 或其他應用程式開啟和分享的安裝套件發起安裝; 預設由 Android 系統確認, 經 Shizuku, Root 或 Dhizuku 授權後亦可以靜默安裝. 不連接 AutoJs6 也能單獨使用.

### 開始使用

1. 從啓動器開啟 3-Setup Installer. 需要靜默安裝時, 在首頁 "授權方式" 中點按 Shizuku, Root 或 Dhizuku 對應的 "授權".
2. 點按 "選擇安裝套件", 選擇一個或多個 APK, APKS, XAPK 等安裝套件.
3. 在安裝對話框中核對版本, 簽章與權限, 然後點按 "安裝".
4. 在 AutoJs6 "插件中心" 啟用本插件後, AutoJs6 中的安裝操作同樣顯示此對話框; 在其他應用程式中開啟或分享安裝套件時也可以選擇 3-Setup Installer.

### 主要功能

- **安裝對話框**: 列出版本變化, 大小, SDK 與簽章比對, 標明新安裝, 更新, 重新安裝或降級; APK 分包, 權限與 "更多選項" 可以展開調整.
- **授權方式**: 未授權時由 Android 逐次確認; 經 Shizuku, Root 或 Dhizuku 授權後可以靜默安裝, 允許降級或授予權限等. 設定中的 "授權方式順序與啟用" 決定自動選擇的順序.
- **批量與記錄**: 一次可以安裝多個應用程式, 首頁顯示進行中的任務與 "最近安裝"; 記錄只保存應用程式資料與結果, 不保存安裝套件.
- **已安裝應用程式**: 從首頁的 "更多" 選單進入, 可以搜尋, 排序, 查看應用程式資料或解除安裝應用程式.
- **預設安裝器**: 把本插件設為開啟 APK 檔案的預設應用程式; 能否設定取決於授權方式與系統限制.
- **安裝設定檔與黑名單**: 在設定中按安裝來源與套件名稱前綴預設安裝選項, 或用 "套件名稱黑名單" 與 "SharedUID 黑名單" 阻止指定應用程式的安裝.
- **簽章檢查**: 新安裝套件的簽章與已安裝應用程式不一致時預設阻止, 只能在安裝對話框中對目前項目放行一次.
- **設定**: 調整 "預設互動方式", 外觀, 啓動器圖標與通知, 亦可以查看 "發行歷史" 或手動 "檢查更新".

### 在腳本中使用

AutoJs6 腳本透過 `installer` 模組安裝, 檢查與解除安裝應用程式. 下例先顯示安裝對話框, 由用戶確認後安裝; 同步方法需要在腳本線程中調用, 不能在 UI 線程中調用:

```js
console.log(installer.status);
try {
    let result = installer.install('./app.apk', { interaction: 'dialog' });
    console.log(result.packageName, result.versionName);
} catch (e) {
    console.error(e.code, e.message);
}
```

- 不寫 `interaction` 時為 `auto`: 已授權特權方式時靜默安裝, 否則由 Android 請求確認.
- 傳入陣列為批量安裝, 返回與來源順序對應的結果, 請逐項檢查 `ok` 與 `error`; `installAsync` 返回 Promise, 可以在 UI 線程中使用.
- `installer.inspect(source)` 只讀取安裝套件的套件名稱, 版本等資料, 不安裝.
- 完整的選項與事件見 [AutoJs6 文檔 > installer](https://supermonster003.github.io/AutoJs6-Documentation/#/installer).

### 運行要求

- Android 7.0 或更高版本. 與 AutoJs6 配合使用需要 AutoJs6 6.8.0 或更高版本, 單獨使用不需要 AutoJs6.
- Shizuku, Root 與 Dhizuku 均為可選, 只在靜默安裝或使用特權選項時需要; Dhizuku 需要 Android 8.0 或更高版本.
- 安裝與解除安裝權限用於請求 Android 確認, 查詢應用程式清單的權限用於已安裝應用程式與版本, 簽章比對; 通知權限用於通知欄安裝與進度通知.
- 僅在手動檢查插件更新時連網, 安裝套件不會上載.

### 常見問題

**已授權仍需確認安裝的原因**

Android 或廠商系統的原則仍可能要求用戶確認. 這時選擇 "自動" 會改由 Android 確認, 選擇靜默方式則以失敗結束並說明原因.

**安裝後無法開啟無障礙服務的原因**

Android 13 起會限制以本機檔案方式安裝的應用程式使用無障礙等受限設定; 經 Shizuku 或 Root 安裝時預設不標記為本機檔案. 對信任的應用程式, 在系統設定的應用程式資料頁右上角選單中允許受限設定, 再開啟無障礙服務; 入口因系統而異.

**無法安裝 .aab 檔案的原因**

Android App Bundle 是發佈格式, 不能直接安裝. 請先用 bundletool 轉換為 .apks 安裝套件; 插件可以顯示 .aab 檔案的套件名稱與模組資料.

**允許降級後仍降級失敗的原因**

"允許降級" 只是向系統提出請求, 是否接受由系統版本, 授權方式以及應用程式是否可調試決定. 失敗時結果中會附上系統返回的訊息.

授權方式, 安裝選項與權限的詳細說明見 [項目主頁](https://github.com/SuperMonster003/AutoJs6-Plugin-Three-Setup-Installer).
