# ast_builder.py

from .ast_nodes import ClassDeclarationNode, CompilationUnitNode, BlockNode, MethodDeclarationNode
from antlr_gen.Java8ParserVisitor import Java8ParserVisitor
from antlr_gen.Java8Parser import Java8Parser


class ASTBuilder(Java8ParserVisitor):
    def visitCompilationUnit(self, ctx: Java8Parser.CompilationUnitContext):
        print(f"visiting compilation unit: {ctx}")
        type_decls = []
        # Assuming your grammar defines a list of typeDeclaration rules.
        for type_decl_ctx in ctx.typeDeclaration():
            node = self.visit(type_decl_ctx)
            if node is not None:
                type_decls.append(node)
        return CompilationUnitNode(type_decls)

    def visitNormalClassDeclaration(
        self, ctx: Java8Parser.NormalClassDeclarationContext
    ):
        # Assuming the rule contains an Identifier token for the class name.
        class_name = ctx.Identifier().getText()
        members = []
        # Visit each member (e.g. methods, fields) in the class body.
        print(f"visiting class declaration: {ctx}")
        for member_ctx in ctx.classBody().classBodyDeclaration():
            member = self.visit(member_ctx)
            if member is not None:
                members.append(member)
        return ClassDeclarationNode(class_name, members)

    def visitMethodDeclaration(self, ctx: Java8Parser.MethodDeclarationContext):
        # Extract the method name from the method header.
        method_name = ctx.methodHeader().methodDeclarator().Identifier().getText()
        body = self.visit(ctx.methodBody())
        print(f"visiting method declaration: {ctx}")
        return MethodDeclarationNode(method_name, body)

    def visitMethodBody(self, ctx: Java8Parser.MethodBodyContext):
        print(f"visiting method body: {ctx}")
        # For simplicity, we capture the full text of the method body.
        # In a complete solution, you might walk the block further to create a detailed AST.
        return BlockNode(ctx.getText())

    # You can add more visitor methods to handle other grammar rules as needed.