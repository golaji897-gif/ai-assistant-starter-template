import 'package:flutter_test/flutter_test.dart';

import 'package:ai_assistant/main.dart';

void main() {
  testWidgets('Starter template home screen renders cleanly', (
    WidgetTester tester,
  ) async {
    await tester.pumpWidget(const MyAiAssistantApp());

    expect(find.text('My AI Assistant'), findsOneWidget);
    expect(find.text('Starter Template Ready'), findsOneWidget);
    expect(find.text('Dual Flavors: strict & upisafe'), findsOneWidget);
  });
}
