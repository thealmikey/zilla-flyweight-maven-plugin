// TODO: license
package io.aklivity.zilla.build.maven.plugins.flyweight.internal.test.types.inner;

import io.aklivity.zilla.build.maven.plugins.flyweight.internal.test.types.Flyweight;
import io.aklivity.zilla.build.maven.plugins.flyweight.internal.test.types.String16FW;
import io.aklivity.zilla.build.maven.plugins.flyweight.internal.test.types.String32FW;
import io.aklivity.zilla.build.maven.plugins.flyweight.internal.test.types.String8FW;
import io.aklivity.zilla.build.maven.plugins.flyweight.internal.test.types.StringFW;
import java.nio.charset.StandardCharsets;
import org.agrona.BitUtil;
import org.agrona.DirectBuffer;
import org.agrona.MutableDirectBuffer;

public final class VariantUint8KindWithString32TypeFW extends Flyweight {
  private static final int FIELD_SIZE_KIND = BitUtil.SIZE_OF_BYTE;

  private static final int FIELD_OFFSET_KIND = 0;

  public static final int KIND_STRING8 = 161;

  private static final int FIELD_OFFSET_STRING8 = FIELD_OFFSET_KIND + FIELD_SIZE_KIND;

  public static final int KIND_STRING16 = 22;

  private static final int FIELD_OFFSET_STRING16 = FIELD_OFFSET_KIND + FIELD_SIZE_KIND;

  public static final int KIND_STRING32 = 177;

  private static final int FIELD_OFFSET_STRING32 = FIELD_OFFSET_KIND + FIELD_SIZE_KIND;

  private final String8FW string8RO = new String8FW();

  private final String16FW string16RO = new String16FW();

  private final String32FW string32RO = new String32FW();

  public int kind() {
    return buffer().getByte(offset() + FIELD_OFFSET_KIND) & 0xFF;
  }

  public StringFW get() {
    switch (kind()) {
      case KIND_STRING8: {
        return string8RO;
      }
      case KIND_STRING16: {
        return string16RO;
      }
      case KIND_STRING32: {
        return string32RO;
      }
      default: {
        throw new IllegalStateException("Unrecognized kind: " + kind());
      }
    }
  }

  @Override
  public VariantUint8KindWithString32TypeFW tryWrap(DirectBuffer buffer, int offset, int maxLimit) {
    if (super.tryWrap(buffer, offset, maxLimit) == null) {
      return null;
    }
    switch (kind()) {
      case KIND_STRING8: {
        if (string8RO.tryWrap(buffer, offset + FIELD_OFFSET_STRING8, maxLimit) == null) {
          return null;
        }
        break;
      }
      case KIND_STRING16: {
        if (string16RO.tryWrap(buffer, offset + FIELD_OFFSET_STRING16, maxLimit) == null) {
          return null;
        }
        break;
      }
      case KIND_STRING32: {
        if (string32RO.tryWrap(buffer, offset + FIELD_OFFSET_STRING32, maxLimit) == null) {
          return null;
        }
        break;
      }
      default: {
        return null;
      }
    }
    if (limit() > maxLimit) {
      return null;
    }
    return this;
  }

  @Override
  public VariantUint8KindWithString32TypeFW wrap(DirectBuffer buffer, int offset, int maxLimit) {
    super.wrap(buffer, offset, maxLimit);
    switch (kind()) {
      case KIND_STRING8: {
        string8RO.wrap(buffer, offset + FIELD_OFFSET_STRING8, maxLimit);
        break;
      }
      case KIND_STRING16: {
        string16RO.wrap(buffer, offset + FIELD_OFFSET_STRING16, maxLimit);
        break;
      }
      case KIND_STRING32: {
        string32RO.wrap(buffer, offset + FIELD_OFFSET_STRING32, maxLimit);
        break;
      }
      default: {
        throw new IllegalStateException("Unrecognized kind: " + kind());
      }
    }
    checkLimit(limit(), maxLimit);
    return this;
  }

  @Override
  public String toString() {
    switch (kind()) {
      case KIND_STRING8: {
        return String.format("VARIANT_UINT8_KIND_WITH_STRING32_TYPE [string8=%s]", string8RO.asString());
      }
      case KIND_STRING16: {
        return String.format("VARIANT_UINT8_KIND_WITH_STRING32_TYPE [string16=%s]", string16RO.asString());
      }
      case KIND_STRING32: {
        return String.format("VARIANT_UINT8_KIND_WITH_STRING32_TYPE [string32=%s]", string32RO.asString());
      }
      default: {
        return String.format("VARIANT_UINT8_KIND_WITH_STRING32_TYPE [unknown]");
      }
    }
  }

  @Override
  public int limit() {
    return get().limit();
  }

  public static final class Builder extends Flyweight.Builder<VariantUint8KindWithString32TypeFW> {
    private final String8FW.Builder string8RW = new String8FW.Builder();

    private final String16FW.Builder string16RW = new String16FW.Builder();

    private final String32FW.Builder string32RW = new String32FW.Builder();

    public Builder() {
      super(new VariantUint8KindWithString32TypeFW());
    }

    public Builder setAsString8(StringFW value) {
      kind(KIND_STRING8);
      String8FW.Builder string8 = string8RW.wrap(buffer(), offset() + FIELD_OFFSET_STRING8, maxLimit());
      string8.set(value.asString(), StandardCharsets.UTF_8);
      String8FW string8RO = string8.build();
      limit(string8RO.limit());
      return this;
    }

    public Builder setAsString16(StringFW value) {
      kind(KIND_STRING16);
      String16FW.Builder string16 = string16RW.wrap(buffer(), offset() + FIELD_OFFSET_STRING16, maxLimit());
      string16.set(value.asString(), StandardCharsets.UTF_8);
      String16FW string16RO = string16.build();
      limit(string16RO.limit());
      return this;
    }

    public Builder setAsString32(StringFW value) {
      kind(KIND_STRING32);
      String32FW.Builder string32 = string32RW.wrap(buffer(), offset() + FIELD_OFFSET_STRING32, maxLimit());
      string32.set(value.asString(), StandardCharsets.UTF_8);
      String32FW string32RO = string32.build();
      limit(string32RO.limit());
      return this;
    }

    public Builder set(StringFW value) {
      int length = value.length();
      int highestByteIndex = Integer.numberOfTrailingZeros(Integer.highestOneBit(length)) >> 3;
      switch (highestByteIndex) {
        case 0: {
        }
        case 4: {
          setAsString8(value);
          break;
        }
        case 1: {
          setAsString16(value);
          break;
        }
        case 2: {
        }
        case 3: {
          setAsString32(value);
          break;
        }
        default: {
          throw new IllegalArgumentException("Illegal value: " + value);
        }
      }
      return this;
    }

    @Override
    public Builder wrap(MutableDirectBuffer buffer, int offset, int maxLimit) {
      super.wrap(buffer, offset, maxLimit);
      return this;
    }

    private Builder kind(int value) {
      buffer().putByte(offset() + FIELD_OFFSET_KIND, (byte)(value & 0xFF));
      return this;
    }
  }
}
