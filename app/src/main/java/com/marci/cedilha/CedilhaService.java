package com.marci.cedilha;

import android.accessibilityservice.AccessibilityService;
import android.os.Bundle;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;

public class CedilhaService extends AccessibilityService {
    private static final char ACUTE_C = '\u0107';   // c with acute
    private static final char CEDILLA_C = '\u00e7'; // c with cedilla

    @Override
    public void onAccessibilityEvent(AccessibilityEvent event) {
        if (event.getEventType() != AccessibilityEvent.TYPE_VIEW_TEXT_CHANGED) {
            return;
        }
        AccessibilityNodeInfo node = event.getSource();
        if (node == null) {
            AccessibilityNodeInfo root = getRootInActiveWindow();
            if (root == null) {
                return;
            }
            node = root.findFocus(AccessibilityNodeInfo.FOCUS_INPUT);
        }
        if (node == null || !node.isEditable() || node.isPassword()) {
            return;
        }
        CharSequence text = node.getText();
        if (text == null) {
            return;
        }
        String value = text.toString();
        if (value.indexOf(ACUTE_C) < 0) {
            return;
        }
        String fixed = value.replace(ACUTE_C, CEDILLA_C);
        int start = node.getTextSelectionStart();
        int end = node.getTextSelectionEnd();
        Bundle args = new Bundle();
        args.putCharSequence(AccessibilityNodeInfo.ACTION_ARGUMENT_SET_TEXT_CHARSEQUENCE, fixed);
        if (node.performAction(AccessibilityNodeInfo.ACTION_SET_TEXT, args)) {
            if (start >= 0 && end >= 0) {
                Bundle selection = new Bundle();
                selection.putInt(AccessibilityNodeInfo.ACTION_ARGUMENT_SELECTION_START_INT,
                        Math.min(start, fixed.length()));
                selection.putInt(AccessibilityNodeInfo.ACTION_ARGUMENT_SELECTION_END_INT,
                        Math.min(end, fixed.length()));
                node.performAction(AccessibilityNodeInfo.ACTION_SET_SELECTION, selection);
            }
        }
    }

    @Override
    public void onInterrupt() {
    }
}
