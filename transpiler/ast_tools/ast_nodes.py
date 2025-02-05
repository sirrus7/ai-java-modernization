# ast_nodes.py

class ASTNode:
    def accept(self, visitor):
        raise NotImplementedError("accept() not implemented in subclass")


class CompilationUnitNode(ASTNode):
    def __init__(self, type_declarations):
        self.type_declarations = type_declarations

    def accept(self, visitor):
        return visitor.visitCompilationUnit(self)

    def __repr__(self):
        return f"CompilationUnitNode({self.type_declarations})"


class ClassDeclarationNode(ASTNode):
    def __init__(self, class_name, members):
        self.class_name = class_name
        self.members = members

    def accept(self, visitor):
        return visitor.visitClassDeclaration(self)

    def __repr__(self):
        return f"ClassDeclarationNode({self.class_name}, {self.members})"


class MethodDeclarationNode(ASTNode):
    def __init__(self, method_name, body):
        self.method_name = method_name
        self.body = body

    def accept(self, visitor):
        return visitor.visitMethodDeclaration(self)

    def __repr__(self):
        return f"MethodDeclarationNode({self.method_name}, {self.body})"


class BlockNode(ASTNode):
    def __init__(self, block_content):
        self.block_content = block_content

    def accept(self, visitor):
        return visitor.visitBlock(self)

    def __repr__(self):
        return f"BlockNode({self.block_content})"