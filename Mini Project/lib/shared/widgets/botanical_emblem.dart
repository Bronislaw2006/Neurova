import 'package:flutter/material.dart';
import '../../core/theme/app_colors.dart';

class BotanicalEmblem extends StatelessWidget {
  final double size;
  final Color leafColor;

  const BotanicalEmblem({
    super.key,
    this.size = 54,
    this.leafColor = AppColors.sage,
  });

  @override
  Widget build(BuildContext context) {
    return CustomPaint(
      size: Size(size, size),
      painter: _BotanicalPainter(leafColor: leafColor),
    );
  }
}

class _BotanicalPainter extends CustomPainter {
  final Color leafColor;

  _BotanicalPainter({required this.leafColor});

  @override
  void paint(Canvas canvas, Size size) {
    final w = size.width;
    final h = size.height;

    final paintMain = Paint()
      ..color = leafColor
      ..style = PaintingStyle.fill
      ..isAntiAlias = true;

    final paintLeft = Paint()
      ..color = leafColor.withValues(alpha: 0.82)
      ..style = PaintingStyle.fill
      ..isAntiAlias = true;

    final paintRight = Paint()
      ..color = leafColor.withValues(alpha: 0.88)
      ..style = PaintingStyle.fill
      ..isAntiAlias = true;

    // Center main leaf
    final centerPath = Path()
      ..moveTo(w * 0.5, h * 0.12)
      ..cubicTo(w * 0.75, h * 0.35, w * 0.75, h * 0.68, w * 0.5, h * 0.92)
      ..cubicTo(w * 0.25, h * 0.68, w * 0.25, h * 0.35, w * 0.5, h * 0.12)
      ..close();
    canvas.drawPath(centerPath, paintMain);

    // Left leaf
    final leftPath = Path()
      ..moveTo(w * 0.46, h * 0.35)
      ..cubicTo(w * 0.14, h * 0.42, w * 0.12, h * 0.72, w * 0.44, h * 0.76)
      ..cubicTo(w * 0.36, h * 0.60, w * 0.40, h * 0.46, w * 0.46, h * 0.35)
      ..close();
    canvas.drawPath(leftPath, paintLeft);

    // Right leaf
    final rightPath = Path()
      ..moveTo(w * 0.54, h * 0.35)
      ..cubicTo(w * 0.86, h * 0.42, w * 0.88, h * 0.72, w * 0.56, h * 0.76)
      ..cubicTo(w * 0.64, h * 0.60, w * 0.60, h * 0.46, w * 0.54, h * 0.35)
      ..close();
    canvas.drawPath(rightPath, paintRight);

    // Center stem accent
    final stemPaint = Paint()
      ..color = Colors.white.withValues(alpha: 0.65)
      ..strokeWidth = w * 0.04
      ..strokeCap = StrokeCap.round
      ..style = PaintingStyle.stroke;

    canvas.drawLine(
      Offset(w * 0.5, h * 0.25),
      Offset(w * 0.5, h * 0.88),
      stemPaint,
    );
  }

  @override
  bool shouldRepaint(covariant _BotanicalPainter oldDelegate) =>
      oldDelegate.leafColor != leafColor;
}
