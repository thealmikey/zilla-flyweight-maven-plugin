// TODO: license
package io.aklivity.zilla.build.maven.plugins.flyweight.internal.test.types.inner;

import io.aklivity.zilla.build.maven.plugins.flyweight.internal.test.types.Array32FW;
import io.aklivity.zilla.build.maven.plugins.flyweight.internal.test.types.ArrayFW;
import io.aklivity.zilla.build.maven.plugins.flyweight.internal.test.types.Flyweight;
import io.aklivity.zilla.build.maven.plugins.flyweight.internal.test.types.String8FW;
import java.nio.charset.StandardCharsets;
import java.util.function.Consumer;
import org.agrona.DirectBuffer;
import org.agrona.MutableDirectBuffer;

public final class StructWithNonPrimitiveFieldsFW extends Flyweight {
  public static final int FIELD_OFFSET_STRING_FIELD = 0;

  public static final int FIELD_OFFSET_ENUM_FIELD = 0;

  public static final int FIELD_OFFSET_UNION_FIELD = 0;

  public static final int FIELD_OFFSET_ARRAY_FIELD = 0;

  public static final int FIELD_OFFSET_LIST_FIELD = 0;

  public static final int FIELD_OFFSET_VARIANT_FIELD = 0;

  private final String8FW stringFieldRO = new String8FW();

  private final EnumWithUint8FW enumFieldRO = new EnumWithUint8FW();

  private final UnionOctetsFW unionFieldRO = new UnionOctetsFW();

  private final Array32FW<UnionOctetsFW> arrayFieldRO = new Array32FW<UnionOctetsFW>(new UnionOctetsFW());

  private final ListWithPhysicalAndLogicalLengthFW listFieldRO = new ListWithPhysicalAndLogicalLengthFW();

  private final VariantEnumKindOfInt8FW variantFieldRO = new VariantEnumKindOfInt8FW();

  public String8FW stringField() {
    return stringFieldRO;
  }

  public EnumWithUint8FW enumField() {
    return enumFieldRO;
  }

  public UnionOctetsFW unionField() {
    return unionFieldRO;
  }

  public Array32FW<UnionOctetsFW> arrayField() {
    return arrayFieldRO;
  }

  public ListWithPhysicalAndLogicalLengthFW listField() {
    return listFieldRO;
  }

  public VariantEnumKindOfInt8FW variantField() {
    return variantFieldRO;
  }

  @Override
  public StructWithNonPrimitiveFieldsFW wrap(DirectBuffer buffer, int offset, int maxLimit) {
    super.wrap(buffer, offset, maxLimit);
    stringFieldRO.wrap(buffer, offset + FIELD_OFFSET_STRING_FIELD, maxLimit);
    enumFieldRO.wrap(buffer, stringFieldRO.limit() + FIELD_OFFSET_ENUM_FIELD, maxLimit);
    unionFieldRO.wrap(buffer, enumFieldRO.limit() + FIELD_OFFSET_UNION_FIELD, maxLimit);
    arrayFieldRO.wrap(buffer, unionFieldRO.limit() + FIELD_OFFSET_ARRAY_FIELD, maxLimit);
    listFieldRO.wrap(buffer, arrayFieldRO.limit() + FIELD_OFFSET_LIST_FIELD, maxLimit);
    variantFieldRO.wrap(buffer, listFieldRO.limit() + FIELD_OFFSET_VARIANT_FIELD, maxLimit);
    checkLimit(limit(), maxLimit);
    return this;
  }

  @Override
  public StructWithNonPrimitiveFieldsFW tryWrap(DirectBuffer buffer, int offset, int maxLimit) {
    if (null == super.tryWrap(buffer, offset, maxLimit)) {
      return null;
    }
    if (null == stringFieldRO.tryWrap(buffer, offset + FIELD_OFFSET_STRING_FIELD, maxLimit)) {
      return null;
    }
    if (null == enumFieldRO.tryWrap(buffer, stringFieldRO.limit() + FIELD_OFFSET_ENUM_FIELD, maxLimit)) {
      return null;
    }
    if (null == unionFieldRO.tryWrap(buffer, enumFieldRO.limit() + FIELD_OFFSET_UNION_FIELD, maxLimit)) {
      return null;
    }
    if (null == arrayFieldRO.tryWrap(buffer, unionFieldRO.limit() + FIELD_OFFSET_ARRAY_FIELD, maxLimit)) {
      return null;
    }
    if (null == listFieldRO.tryWrap(buffer, arrayFieldRO.limit() + FIELD_OFFSET_LIST_FIELD, maxLimit)) {
      return null;
    }
    if (null == variantFieldRO.tryWrap(buffer, listFieldRO.limit() + FIELD_OFFSET_VARIANT_FIELD, maxLimit)) {
      return null;
    }
    if (limit() > maxLimit) {
      return null;
    }
    return this;
  }

  @Override
  public int limit() {
    return variantFieldRO.limit();
  }

  @Override
  public String toString() {
    return String.format("STRUCT_WITH_NON_PRIMITIVE_FIELDS [stringField=%s, enumField=%s, unionField=%s, arrayField=%s, listField=%s, variantField=%s]", stringFieldRO.asString(), enumField(), unionField(), arrayField(), listField(), variantField());
  }

  public static final class Builder extends Flyweight.Builder<StructWithNonPrimitiveFieldsFW> {
    private static final int INDEX_STRING_FIELD = 0;

    private static final int INDEX_ENUM_FIELD = 1;

    private static final int INDEX_UNION_FIELD = 2;

    private static final int INDEX_ARRAY_FIELD = 3;

    private static final int INDEX_LIST_FIELD = 4;

    private static final int INDEX_VARIANT_FIELD = 5;

    private static final int FIELD_COUNT = 6;

    private final String8FW.Builder stringFieldRW = new String8FW.Builder();

    private final EnumWithUint8FW.Builder enumFieldRW = new EnumWithUint8FW.Builder();

    private final UnionOctetsFW.Builder unionFieldRW = new UnionOctetsFW.Builder();

    private final Array32FW.Builder<UnionOctetsFW.Builder, UnionOctetsFW> arrayFieldRW = new Array32FW.Builder<UnionOctetsFW.Builder, UnionOctetsFW>(new UnionOctetsFW.Builder(), new UnionOctetsFW());

    private final ListWithPhysicalAndLogicalLengthFW.Builder listFieldRW = new ListWithPhysicalAndLogicalLengthFW.Builder();

    private final VariantEnumKindOfInt8FW.Builder variantFieldRW = new VariantEnumKindOfInt8FW.Builder();

    private int lastFieldSet = -1;

    public Builder() {
      super(new StructWithNonPrimitiveFieldsFW());
    }

    private String8FW.Builder stringField() {
      assert lastFieldSet == INDEX_STRING_FIELD - 1;
      return stringFieldRW.wrap(buffer(), limit(), maxLimit());
    }

    public Builder stringField(String value) {
      String8FW.Builder stringFieldRW = stringField();
      stringFieldRW.set(value, StandardCharsets.UTF_8);
      lastFieldSet = INDEX_STRING_FIELD;
      limit(stringFieldRW.build().limit());
      return this;
    }

    public Builder stringField(String8FW value) {
      String8FW.Builder stringFieldRW = stringField();
      stringFieldRW.set(value);
      lastFieldSet = INDEX_STRING_FIELD;
      limit(stringFieldRW.build().limit());
      return this;
    }

    public Builder stringField(DirectBuffer buffer, int offset, int length) {
      String8FW.Builder stringFieldRW = stringField();
      stringFieldRW.set(buffer, offset, length);
      lastFieldSet = INDEX_STRING_FIELD;
      limit(stringFieldRW.build().limit());
      return this;
    }

    public Builder stringField(Consumer<String8FW.Builder> mutator) {
      String8FW.Builder stringFieldRW = stringField();
      mutator.accept(stringFieldRW);
      limit(stringFieldRW.build().limit());
      lastFieldSet = INDEX_STRING_FIELD;
      return this;
    }

    public Builder enumField(Consumer<EnumWithUint8FW.Builder> mutator) {
      assert lastFieldSet == INDEX_ENUM_FIELD - 1;
      EnumWithUint8FW.Builder enumFieldRW = this.enumFieldRW.wrap(buffer(), limit(), maxLimit());
      mutator.accept(enumFieldRW);
      limit(enumFieldRW.build().limit());
      lastFieldSet = INDEX_ENUM_FIELD;
      return this;
    }

    public Builder enumField(EnumWithUint8FW field) {
      assert lastFieldSet == INDEX_ENUM_FIELD - 1;
      int newLimit = limit() + field.sizeof();
      checkLimit(newLimit, maxLimit());
      buffer().putBytes(limit(), field.buffer(), field.offset(), field.sizeof());
      limit(newLimit);
      lastFieldSet = INDEX_ENUM_FIELD;
      return this;
    }

    public Builder unionField(Consumer<UnionOctetsFW.Builder> mutator) {
      assert lastFieldSet == INDEX_UNION_FIELD - 1;
      UnionOctetsFW.Builder unionFieldRW = this.unionFieldRW.wrap(buffer(), limit(), maxLimit());
      mutator.accept(unionFieldRW);
      limit(unionFieldRW.build().limit());
      lastFieldSet = INDEX_UNION_FIELD;
      return this;
    }

    public Builder unionField(UnionOctetsFW field) {
      assert lastFieldSet == INDEX_UNION_FIELD - 1;
      int newLimit = limit() + field.sizeof();
      checkLimit(newLimit, maxLimit());
      buffer().putBytes(limit(), field.buffer(), field.offset(), field.sizeof());
      limit(newLimit);
      lastFieldSet = INDEX_UNION_FIELD;
      return this;
    }

    public Builder arrayField(
        Consumer<Array32FW.Builder<UnionOctetsFW.Builder, UnionOctetsFW>> mutator) {
      if (lastFieldSet < INDEX_UNION_FIELD) {
        unionField(b -> { });
      }
      assert lastFieldSet == INDEX_ARRAY_FIELD - 1;
      Array32FW.Builder<UnionOctetsFW.Builder, UnionOctetsFW> arrayFieldRW = this.arrayFieldRW.wrap(buffer(), limit(), maxLimit());
      mutator.accept(arrayFieldRW);
      limit(arrayFieldRW.build().limit());
      lastFieldSet = INDEX_ARRAY_FIELD;
      return this;
    }

    public Builder arrayField(Array32FW<UnionOctetsFW> field) {
      if (lastFieldSet < INDEX_UNION_FIELD) {
        unionField(b -> { });
      }
      assert lastFieldSet == INDEX_ARRAY_FIELD - 1;
      int newLimit = limit() + field.sizeof();
      checkLimit(newLimit, maxLimit());
      buffer().putBytes(limit(), field.buffer(), field.offset(), field.sizeof());
      limit(newLimit);
      lastFieldSet = INDEX_ARRAY_FIELD;
      return this;
    }

    public Builder arrayFieldItem(Consumer<UnionOctetsFW.Builder> mutator) {
      if (lastFieldSet < INDEX_UNION_FIELD) {
        unionField(b -> { });
      }
      assert lastFieldSet >= INDEX_ARRAY_FIELD - 1;
      if (lastFieldSet < INDEX_ARRAY_FIELD) {
        arrayFieldRW.wrap(buffer(), limit(), maxLimit());
      }
      arrayFieldRW.item(mutator);
      limit(arrayFieldRW.build().limit());
      lastFieldSet = INDEX_ARRAY_FIELD;
      return this;
    }

    public Builder listField(Consumer<ListWithPhysicalAndLogicalLengthFW.Builder> mutator) {
      if (lastFieldSet < INDEX_ARRAY_FIELD) {
        arrayField(b -> { });
      }
      assert lastFieldSet == INDEX_LIST_FIELD - 1;
      ListWithPhysicalAndLogicalLengthFW.Builder listFieldRW = this.listFieldRW.wrap(buffer(), limit(), maxLimit());
      mutator.accept(listFieldRW);
      limit(listFieldRW.build().limit());
      lastFieldSet = INDEX_LIST_FIELD;
      return this;
    }

    public Builder listField(ListWithPhysicalAndLogicalLengthFW field) {
      if (lastFieldSet < INDEX_ARRAY_FIELD) {
        arrayField(b -> { });
      }
      assert lastFieldSet == INDEX_LIST_FIELD - 1;
      int newLimit = limit() + field.sizeof();
      checkLimit(newLimit, maxLimit());
      buffer().putBytes(limit(), field.buffer(), field.offset(), field.sizeof());
      limit(newLimit);
      lastFieldSet = INDEX_LIST_FIELD;
      return this;
    }

    public Builder variantField(Consumer<VariantEnumKindOfInt8FW.Builder> mutator) {
      if (lastFieldSet < INDEX_LIST_FIELD) {
        listField(b -> { });
      }
      assert lastFieldSet == INDEX_VARIANT_FIELD - 1;
      VariantEnumKindOfInt8FW.Builder variantFieldRW = this.variantFieldRW.wrap(buffer(), limit(), maxLimit());
      mutator.accept(variantFieldRW);
      limit(variantFieldRW.build().limit());
      lastFieldSet = INDEX_VARIANT_FIELD;
      return this;
    }

    public Builder variantField(VariantEnumKindOfInt8FW field) {
      if (lastFieldSet < INDEX_LIST_FIELD) {
        listField(b -> { });
      }
      assert lastFieldSet == INDEX_VARIANT_FIELD - 1;
      int newLimit = limit() + field.sizeof();
      checkLimit(newLimit, maxLimit());
      buffer().putBytes(limit(), field.buffer(), field.offset(), field.sizeof());
      limit(newLimit);
      lastFieldSet = INDEX_VARIANT_FIELD;
      return this;
    }

    @Override
    public Builder wrap(MutableDirectBuffer buffer, int offset, int maxLimit) {
      super.wrap(buffer, offset, maxLimit);
      lastFieldSet = -1;
      limit(offset);
      return this;
    }

    @Override
    public Builder wrap(ArrayFW.Builder<?, ?, ?> array) {
      super.wrap(array);
      lastFieldSet = -1;
      return this;
    }

    @Override
    public Builder rewrap() {
      super.rewrap();
      return this;
    }

    @Override
    public Builder set(StructWithNonPrimitiveFieldsFW value) {
      super.set(value);
      lastFieldSet = FIELD_COUNT - 1;
      return this;
    }

    @Override
    public StructWithNonPrimitiveFieldsFW build() {
      if (lastFieldSet < INDEX_VARIANT_FIELD) {
        variantField(b -> { });
      }
      assert lastFieldSet == FIELD_COUNT - 1;
      lastFieldSet = -1;
      return super.build();
    }
  }
}
