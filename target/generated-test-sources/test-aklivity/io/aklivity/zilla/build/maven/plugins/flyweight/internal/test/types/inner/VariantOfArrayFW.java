// TODO: license
package io.aklivity.zilla.build.maven.plugins.flyweight.internal.test.types.inner;

import io.aklivity.zilla.build.maven.plugins.flyweight.internal.test.types.Array32FW;
import io.aklivity.zilla.build.maven.plugins.flyweight.internal.test.types.Array8FW;
import io.aklivity.zilla.build.maven.plugins.flyweight.internal.test.types.ArrayFW;
import io.aklivity.zilla.build.maven.plugins.flyweight.internal.test.types.Flyweight;
import java.util.function.Consumer;
import java.util.function.Predicate;
import org.agrona.DirectBuffer;
import org.agrona.MutableDirectBuffer;

public final class VariantOfArrayFW<V extends Flyweight> extends ArrayFW<V> {
  public static final EnumWithInt8 KIND_ARRAY32 = EnumWithInt8.SEVEN;

  public static final EnumWithInt8 KIND_ARRAY8 = EnumWithInt8.EIGHT;

  private final EnumWithInt8FW enumWithInt8RO = new EnumWithInt8FW();

  private final Array32FW<V> array32RO;

  private final Array8FW<V> array8RO;

  public VariantOfArrayFW(V type) {
    array32RO = new Array32FW<>(type);
    array8RO = new Array8FW<>(type);
  }

  @Override
  public int length() {
    return get().length();
  }

  @Override
  public int fieldCount() {
    return get().fieldCount();
  }

  @Override
  public int fieldsOffset() {
    return get().fieldsOffset();
  }

  @Override
  public int maxLength() {
    return get().maxLength();
  }

  @Override
  public void forEach(Consumer<? super V> consumer) {
    get().forEach(consumer);
  }

  @Override
  public boolean anyMatch(Predicate<? super V> predicate) {
    return get().anyMatch(predicate);
  }

  @Override
  public V matchFirst(Predicate<? super V> predicate) {
    return get().matchFirst(predicate);
  }

  @Override
  public boolean isEmpty() {
    return get().isEmpty();
  }

  @Override
  public DirectBuffer items() {
    return get().items();
  }

  @Override
  public void maxLength(int maxLength) {
    get().maxLength(maxLength);
  }

  public EnumWithInt8 kind() {
    return enumWithInt8RO.get();
  }

  public ArrayFW<V> get() {
    switch (kind()) {
      case SEVEN: {
        return array32RO;
      }
      case EIGHT: {
        return array8RO;
      }
      default: {
        throw new IllegalStateException("Unrecognized kind: " + kind());
      }
    }
  }

  @Override
  public VariantOfArrayFW<V> tryWrap(DirectBuffer buffer, int offset, int maxLimit) {
    if (super.tryWrap(buffer, offset, maxLimit) == null) {
      return null;
    }
    final EnumWithInt8FW enumWithInt8 = enumWithInt8RO.tryWrap(buffer, offset, maxLimit);
    if (enumWithInt8 == null) {
      return null;
    }
    if (kind() == null) {
      return null;
    }
    switch (kind()) {
      case SEVEN: {
        if (array32RO.tryWrap(buffer, offset + enumWithInt8.sizeof(), maxLimit) == null) {
          return null;
        }
        break;
      }
      case EIGHT: {
        if (array8RO.tryWrap(buffer, offset + enumWithInt8.sizeof(), maxLimit) == null) {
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
  public VariantOfArrayFW<V> wrap(DirectBuffer buffer, int offset, int maxLimit) {
    super.wrap(buffer, offset, maxLimit);
    final EnumWithInt8FW enumWithInt8 = enumWithInt8RO.wrap(buffer, offset, maxLimit);
    switch (enumWithInt8.get()) {
      case SEVEN: {
        array32RO.wrap(buffer, offset + enumWithInt8.sizeof(), maxLimit);
        break;
      }
      case EIGHT: {
        array8RO.wrap(buffer, offset + enumWithInt8.sizeof(), maxLimit);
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
    return get().toString();
  }

  @Override
  public int limit() {
    return get().limit();
  }

  public static final class Builder<B extends Flyweight.Builder<V>, V extends Flyweight> extends ArrayFW.Builder<VariantOfArrayFW<V>, B, V> {
    private final EnumWithInt8FW.Builder enumWithInt8RW = new EnumWithInt8FW.Builder();

    private final Array32FW.Builder<B, V> array32RW;

    private final Array8FW.Builder<B, V> array8RW;

    public Builder(B itemRW, V itemRO) {
      super(new VariantOfArrayFW<>(itemRO));
      array32RW = new Array32FW.Builder<>(itemRW, itemRO);
      array8RW = new Array8FW.Builder<>(itemRW, itemRO);
    }

    @Override
    public Builder<B, V> item(Consumer<B> consumer) {
      array32RW.item(consumer);
      limit(array32RW.limit());
      return this;
    }

    @Override
    public Builder<B, V> items(DirectBuffer buffer, int srcOffset, int length, int fieldCount,
        int maxLength) {
      array32RW.items(buffer, srcOffset, length, fieldCount, maxLength);
      limit(array32RW.limit());
      return this;
    }

    @Override
    public int fieldsOffset() {
      return array32RW.fieldsOffset();
    }

    @Override
    public Builder<B, V> wrap(MutableDirectBuffer buffer, int offset, int maxLimit) {
      super.wrap(buffer, offset, maxLimit);
      kind(KIND_ARRAY32);
      array32RW.wrap(buffer, limit(), maxLimit);
      return this;
    }

    @Override
    public VariantOfArrayFW<V> build() {
      Array32FW<V> array32 = array32RW.build();
      long length = Math.max(array32.length(), array32.fieldCount());
      int highestByteIndex = Long.numberOfTrailingZeros(Long.highestOneBit(length)) >> 3;
      switch (highestByteIndex) {
        case 0: {
        }
        case 8: {
          enumWithInt8RW.wrap(buffer(), offset(), maxLimit());
          enumWithInt8RW.set(KIND_ARRAY8);
          int fieldCount = array32.fieldCount();
          array8RW.wrap(buffer(), enumWithInt8RW.limit(), maxLimit());
          array8RW.items(array32.items(), 0, array32.items().capacity(), fieldCount, array32.maxLength());
          limit(array8RW.limit());
          break;
        }
        case 1: {
        }
        case 2: {
        }
        case 3: {
          limit(array32.limit());
          break;
        }
        default: {
          throw new IllegalArgumentException("Illegal length: " + length);
        }
      }
      final VariantOfArrayFW<V> variant = super.build();
      variant.maxLength(array32.maxLength());
      return variant;
    }

    private Builder<B, V> kind(EnumWithInt8 value) {
      enumWithInt8RW.wrap(buffer(), offset(), maxLimit());
      enumWithInt8RW.set(value);
      limit(enumWithInt8RW.build().limit());
      return this;
    }
  }
}
