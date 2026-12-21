package com.iosstyle.systemui.components;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;

public class GlassPanel extends View {

        private final Paint paint = new Paint(Paint.ANTI_ALIAS_FLAG);
            private final RectF bounds = new RectF();

                public GlassPanel(Context context) {
                            super(context);
                                    setWillNotDraw(false);
                }

                    @Override
                        protected void onDraw(Canvas canvas) {
                                    super.onDraw(canvas);

                                            bounds.set(0, 0, getWidth(), getHeight());

                                                    paint.setColor(0xB3202028);
                                                            canvas.drawRoundRect(bounds, 28f, 28f, paint);

                                                                    paint.setColor(0x55FFFFFF);
                                                                            paint.setStyle(Paint.Style.STROKE);
                                                                                    paint.setStrokeWidth(1.5f);
                                                                                            canvas.drawRoundRect(bounds, 28f, 28f, paint);

                                                                                                    paint.setStyle(Paint.Style.FILL);
                        }
}
