// Generated from io/aklivity/zilla/build/maven/plugins/flyweight/internal/parser/Flyweight.g4 by ANTLR 4.13.0
package io.aklivity.zilla.build.maven.plugins.flyweight.internal.parser;
import org.antlr.v4.runtime.tree.ParseTreeVisitor;

/**
 * This interface defines a complete generic visitor for a parse tree produced
 * by {@link FlyweightParser}.
 *
 * @param <T> The return type of the visit operation. Use {@link Void} for
 * operations with no return type.
 */
public interface FlyweightVisitor<T> extends ParseTreeVisitor<T> {
	/**
	 * Visit a parse tree produced by {@link FlyweightParser#specification}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitSpecification(FlyweightParser.SpecificationContext ctx);
	/**
	 * Visit a parse tree produced by {@link FlyweightParser#scope}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitScope(FlyweightParser.ScopeContext ctx);
	/**
	 * Visit a parse tree produced by {@link FlyweightParser#option}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitOption(FlyweightParser.OptionContext ctx);
	/**
	 * Visit a parse tree produced by {@link FlyweightParser#optionByteOrder}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitOptionByteOrder(FlyweightParser.OptionByteOrderContext ctx);
	/**
	 * Visit a parse tree produced by {@link FlyweightParser#scoped_name}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitScoped_name(FlyweightParser.Scoped_nameContext ctx);
	/**
	 * Visit a parse tree produced by {@link FlyweightParser#definition}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitDefinition(FlyweightParser.DefinitionContext ctx);
	/**
	 * Visit a parse tree produced by {@link FlyweightParser#positive_int_const}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitPositive_int_const(FlyweightParser.Positive_int_constContext ctx);
	/**
	 * Visit a parse tree produced by {@link FlyweightParser#type_decl}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitType_decl(FlyweightParser.Type_declContext ctx);
	/**
	 * Visit a parse tree produced by {@link FlyweightParser#type_declarator}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitType_declarator(FlyweightParser.Type_declaratorContext ctx);
	/**
	 * Visit a parse tree produced by {@link FlyweightParser#type_spec}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitType_spec(FlyweightParser.Type_specContext ctx);
	/**
	 * Visit a parse tree produced by {@link FlyweightParser#simple_type_spec}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitSimple_type_spec(FlyweightParser.Simple_type_specContext ctx);
	/**
	 * Visit a parse tree produced by {@link FlyweightParser#base_type_spec}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitBase_type_spec(FlyweightParser.Base_type_specContext ctx);
	/**
	 * Visit a parse tree produced by {@link FlyweightParser#constr_type_spec}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitConstr_type_spec(FlyweightParser.Constr_type_specContext ctx);
	/**
	 * Visit a parse tree produced by {@link FlyweightParser#declarators}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitDeclarators(FlyweightParser.DeclaratorsContext ctx);
	/**
	 * Visit a parse tree produced by {@link FlyweightParser#declarator}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitDeclarator(FlyweightParser.DeclaratorContext ctx);
	/**
	 * Visit a parse tree produced by {@link FlyweightParser#integer_type}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitInteger_type(FlyweightParser.Integer_typeContext ctx);
	/**
	 * Visit a parse tree produced by {@link FlyweightParser#signed_integer_type}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitSigned_integer_type(FlyweightParser.Signed_integer_typeContext ctx);
	/**
	 * Visit a parse tree produced by {@link FlyweightParser#unsigned_integer_type}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitUnsigned_integer_type(FlyweightParser.Unsigned_integer_typeContext ctx);
	/**
	 * Visit a parse tree produced by {@link FlyweightParser#int8_type}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitInt8_type(FlyweightParser.Int8_typeContext ctx);
	/**
	 * Visit a parse tree produced by {@link FlyweightParser#int16_type}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitInt16_type(FlyweightParser.Int16_typeContext ctx);
	/**
	 * Visit a parse tree produced by {@link FlyweightParser#int24_type}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitInt24_type(FlyweightParser.Int24_typeContext ctx);
	/**
	 * Visit a parse tree produced by {@link FlyweightParser#int32_type}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitInt32_type(FlyweightParser.Int32_typeContext ctx);
	/**
	 * Visit a parse tree produced by {@link FlyweightParser#int64_type}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitInt64_type(FlyweightParser.Int64_typeContext ctx);
	/**
	 * Visit a parse tree produced by {@link FlyweightParser#uint8_type}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitUint8_type(FlyweightParser.Uint8_typeContext ctx);
	/**
	 * Visit a parse tree produced by {@link FlyweightParser#uint16_type}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitUint16_type(FlyweightParser.Uint16_typeContext ctx);
	/**
	 * Visit a parse tree produced by {@link FlyweightParser#uint24_type}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitUint24_type(FlyweightParser.Uint24_typeContext ctx);
	/**
	 * Visit a parse tree produced by {@link FlyweightParser#uint32_type}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitUint32_type(FlyweightParser.Uint32_typeContext ctx);
	/**
	 * Visit a parse tree produced by {@link FlyweightParser#uint64_type}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitUint64_type(FlyweightParser.Uint64_typeContext ctx);
	/**
	 * Visit a parse tree produced by {@link FlyweightParser#varuint32_type}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitVaruint32_type(FlyweightParser.Varuint32_typeContext ctx);
	/**
	 * Visit a parse tree produced by {@link FlyweightParser#varuint32n_type}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitVaruint32n_type(FlyweightParser.Varuint32n_typeContext ctx);
	/**
	 * Visit a parse tree produced by {@link FlyweightParser#varint32_type}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitVarint32_type(FlyweightParser.Varint32_typeContext ctx);
	/**
	 * Visit a parse tree produced by {@link FlyweightParser#varint64_type}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitVarint64_type(FlyweightParser.Varint64_typeContext ctx);
	/**
	 * Visit a parse tree produced by {@link FlyweightParser#octets_type}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitOctets_type(FlyweightParser.Octets_typeContext ctx);
	/**
	 * Visit a parse tree produced by {@link FlyweightParser#unbounded_octets_type}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitUnbounded_octets_type(FlyweightParser.Unbounded_octets_typeContext ctx);
	/**
	 * Visit a parse tree produced by {@link FlyweightParser#enum_type}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitEnum_type(FlyweightParser.Enum_typeContext ctx);
	/**
	 * Visit a parse tree produced by {@link FlyweightParser#enum_explicit_type}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitEnum_explicit_type(FlyweightParser.Enum_explicit_typeContext ctx);
	/**
	 * Visit a parse tree produced by {@link FlyweightParser#enum_values}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitEnum_values(FlyweightParser.Enum_valuesContext ctx);
	/**
	 * Visit a parse tree produced by {@link FlyweightParser#enum_value_non_terminal}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitEnum_value_non_terminal(FlyweightParser.Enum_value_non_terminalContext ctx);
	/**
	 * Visit a parse tree produced by {@link FlyweightParser#enum_value_terminal}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitEnum_value_terminal(FlyweightParser.Enum_value_terminalContext ctx);
	/**
	 * Visit a parse tree produced by {@link FlyweightParser#enum_value}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitEnum_value(FlyweightParser.Enum_valueContext ctx);
	/**
	 * Visit a parse tree produced by {@link FlyweightParser#struct_type}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitStruct_type(FlyweightParser.Struct_typeContext ctx);
	/**
	 * Visit a parse tree produced by {@link FlyweightParser#type_id}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitType_id(FlyweightParser.Type_idContext ctx);
	/**
	 * Visit a parse tree produced by {@link FlyweightParser#member_list}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitMember_list(FlyweightParser.Member_listContext ctx);
	/**
	 * Visit a parse tree produced by {@link FlyweightParser#member}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitMember(FlyweightParser.MemberContext ctx);
	/**
	 * Visit a parse tree produced by {@link FlyweightParser#uint_member_with_default}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitUint_member_with_default(FlyweightParser.Uint_member_with_defaultContext ctx);
	/**
	 * Visit a parse tree produced by {@link FlyweightParser#int_member_with_default}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitInt_member_with_default(FlyweightParser.Int_member_with_defaultContext ctx);
	/**
	 * Visit a parse tree produced by {@link FlyweightParser#string_member_with_default}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitString_member_with_default(FlyweightParser.String_member_with_defaultContext ctx);
	/**
	 * Visit a parse tree produced by {@link FlyweightParser#string_member_with_null_default}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitString_member_with_null_default(FlyweightParser.String_member_with_null_defaultContext ctx);
	/**
	 * Visit a parse tree produced by {@link FlyweightParser#octets_member_with_default}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitOctets_member_with_default(FlyweightParser.Octets_member_with_defaultContext ctx);
	/**
	 * Visit a parse tree produced by {@link FlyweightParser#enum_member_with_default}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitEnum_member_with_default(FlyweightParser.Enum_member_with_defaultContext ctx);
	/**
	 * Visit a parse tree produced by {@link FlyweightParser#integer_array_member}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitInteger_array_member(FlyweightParser.Integer_array_memberContext ctx);
	/**
	 * Visit a parse tree produced by {@link FlyweightParser#varint_array_member}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitVarint_array_member(FlyweightParser.Varint_array_memberContext ctx);
	/**
	 * Visit a parse tree produced by {@link FlyweightParser#array_member}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitArray_member(FlyweightParser.Array_memberContext ctx);
	/**
	 * Visit a parse tree produced by {@link FlyweightParser#default_null}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitDefault_null(FlyweightParser.Default_nullContext ctx);
	/**
	 * Visit a parse tree produced by {@link FlyweightParser#list_type}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitList_type(FlyweightParser.List_typeContext ctx);
	/**
	 * Visit a parse tree produced by {@link FlyweightParser#list_params}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitList_params(FlyweightParser.List_paramsContext ctx);
	/**
	 * Visit a parse tree produced by {@link FlyweightParser#list_using}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitList_using(FlyweightParser.List_usingContext ctx);
	/**
	 * Visit a parse tree produced by {@link FlyweightParser#list_members}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitList_members(FlyweightParser.List_membersContext ctx);
	/**
	 * Visit a parse tree produced by {@link FlyweightParser#list_member}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitList_member(FlyweightParser.List_memberContext ctx);
	/**
	 * Visit a parse tree produced by {@link FlyweightParser#non_primitive_member_with_default}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitNon_primitive_member_with_default(FlyweightParser.Non_primitive_member_with_defaultContext ctx);
	/**
	 * Visit a parse tree produced by {@link FlyweightParser#list_unbounded_member}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitList_unbounded_member(FlyweightParser.List_unbounded_memberContext ctx);
	/**
	 * Visit a parse tree produced by {@link FlyweightParser#unbounded_member}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitUnbounded_member(FlyweightParser.Unbounded_memberContext ctx);
	/**
	 * Visit a parse tree produced by {@link FlyweightParser#unbounded_octets_member}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitUnbounded_octets_member(FlyweightParser.Unbounded_octets_memberContext ctx);
	/**
	 * Visit a parse tree produced by {@link FlyweightParser#member_with_parametric_type}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitMember_with_parametric_type(FlyweightParser.Member_with_parametric_typeContext ctx);
	/**
	 * Visit a parse tree produced by {@link FlyweightParser#map_type}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitMap_type(FlyweightParser.Map_typeContext ctx);
	/**
	 * Visit a parse tree produced by {@link FlyweightParser#union_type}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitUnion_type(FlyweightParser.Union_typeContext ctx);
	/**
	 * Visit a parse tree produced by {@link FlyweightParser#case_list}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitCase_list(FlyweightParser.Case_listContext ctx);
	/**
	 * Visit a parse tree produced by {@link FlyweightParser#case_member}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitCase_member(FlyweightParser.Case_memberContext ctx);
	/**
	 * Visit a parse tree produced by {@link FlyweightParser#variant_type}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitVariant_type(FlyweightParser.Variant_typeContext ctx);
	/**
	 * Visit a parse tree produced by {@link FlyweightParser#kind}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitKind(FlyweightParser.KindContext ctx);
	/**
	 * Visit a parse tree produced by {@link FlyweightParser#variant_of_type}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitVariant_of_type(FlyweightParser.Variant_of_typeContext ctx);
	/**
	 * Visit a parse tree produced by {@link FlyweightParser#variant_case_list}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitVariant_case_list(FlyweightParser.Variant_case_listContext ctx);
	/**
	 * Visit a parse tree produced by {@link FlyweightParser#variant_case_list_without_of}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitVariant_case_list_without_of(FlyweightParser.Variant_case_list_without_ofContext ctx);
	/**
	 * Visit a parse tree produced by {@link FlyweightParser#variant_case_member}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitVariant_case_member(FlyweightParser.Variant_case_memberContext ctx);
	/**
	 * Visit a parse tree produced by {@link FlyweightParser#variant_case_member_no_type}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitVariant_case_member_no_type(FlyweightParser.Variant_case_member_no_typeContext ctx);
	/**
	 * Visit a parse tree produced by {@link FlyweightParser#variant_case_member_without_of}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitVariant_case_member_without_of(FlyweightParser.Variant_case_member_without_ofContext ctx);
	/**
	 * Visit a parse tree produced by {@link FlyweightParser#variant_case_value}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitVariant_case_value(FlyweightParser.Variant_case_valueContext ctx);
	/**
	 * Visit a parse tree produced by {@link FlyweightParser#variant_member}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitVariant_member(FlyweightParser.Variant_memberContext ctx);
	/**
	 * Visit a parse tree produced by {@link FlyweightParser#variant_member_without_of}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitVariant_member_without_of(FlyweightParser.Variant_member_without_ofContext ctx);
	/**
	 * Visit a parse tree produced by {@link FlyweightParser#defined_variant_member}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitDefined_variant_member(FlyweightParser.Defined_variant_memberContext ctx);
	/**
	 * Visit a parse tree produced by {@link FlyweightParser#defined_variant_member_with_parametric_type}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitDefined_variant_member_with_parametric_type(FlyweightParser.Defined_variant_member_with_parametric_typeContext ctx);
	/**
	 * Visit a parse tree produced by {@link FlyweightParser#variant_list_member}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitVariant_list_member(FlyweightParser.Variant_list_memberContext ctx);
	/**
	 * Visit a parse tree produced by {@link FlyweightParser#variant_array_member}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitVariant_array_member(FlyweightParser.Variant_array_memberContext ctx);
	/**
	 * Visit a parse tree produced by {@link FlyweightParser#variant_map_member}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitVariant_map_member(FlyweightParser.Variant_map_memberContext ctx);
	/**
	 * Visit a parse tree produced by {@link FlyweightParser#variant_octets_member}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitVariant_octets_member(FlyweightParser.Variant_octets_memberContext ctx);
	/**
	 * Visit a parse tree produced by {@link FlyweightParser#typedef_type}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitTypedef_type(FlyweightParser.Typedef_typeContext ctx);
	/**
	 * Visit a parse tree produced by {@link FlyweightParser#array_type}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitArray_type(FlyweightParser.Array_typeContext ctx);
	/**
	 * Visit a parse tree produced by {@link FlyweightParser#map_keyword}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitMap_keyword(FlyweightParser.Map_keywordContext ctx);
	/**
	 * Visit a parse tree produced by {@link FlyweightParser#string_type}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitString_type(FlyweightParser.String_typeContext ctx);
	/**
	 * Visit a parse tree produced by {@link FlyweightParser#string8_type}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitString8_type(FlyweightParser.String8_typeContext ctx);
	/**
	 * Visit a parse tree produced by {@link FlyweightParser#string16_type}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitString16_type(FlyweightParser.String16_typeContext ctx);
	/**
	 * Visit a parse tree produced by {@link FlyweightParser#string32_type}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitString32_type(FlyweightParser.String32_typeContext ctx);
	/**
	 * Visit a parse tree produced by {@link FlyweightParser#varstring_type}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitVarstring_type(FlyweightParser.Varstring_typeContext ctx);
	/**
	 * Visit a parse tree produced by {@link FlyweightParser#list_keyword}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitList_keyword(FlyweightParser.List_keywordContext ctx);
	/**
	 * Visit a parse tree produced by {@link FlyweightParser#array_keyword}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitArray_keyword(FlyweightParser.Array_keywordContext ctx);
	/**
	 * Visit a parse tree produced by {@link FlyweightParser#octets_keyword}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitOctets_keyword(FlyweightParser.Octets_keywordContext ctx);
	/**
	 * Visit a parse tree produced by {@link FlyweightParser#int_literal}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitInt_literal(FlyweightParser.Int_literalContext ctx);
	/**
	 * Visit a parse tree produced by {@link FlyweightParser#uint_literal}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitUint_literal(FlyweightParser.Uint_literalContext ctx);
	/**
	 * Visit a parse tree produced by {@link FlyweightParser#string_literal}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitString_literal(FlyweightParser.String_literalContext ctx);
	/**
	 * Visit a parse tree produced by {@link FlyweightParser#variant_int_literal}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitVariant_int_literal(FlyweightParser.Variant_int_literalContext ctx);
}