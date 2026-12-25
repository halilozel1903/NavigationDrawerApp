#!/usr/bin/env bash
source "$(dirname "$0")/lib.sh"

launch
shot home "Navigation Drawer"
tap "Open the menu"
shot drawer "Linux commands"

# The back button closes the drawer and keeps the app open.
adb shell input keyevent KEYCODE_BACK
sleep 2
shot after-back "Navigation Drawer"

tap "Open the menu"
tap "Linux distributions"
shot topic "Linux distributions"
