import { TreeNode } from "./models";

export class Codec {
  serialize(root: TreeNode | null): string {
    const tokens: string[] = [];
    const write = (node: TreeNode | null): void => {
      if (node === null) {
        tokens.push("#");
        return;
      }
      tokens.push(String(node.val));
      write(node.left);
      write(node.right);
    };
    write(root);
    return tokens.join(",");
  }

  deserialize(data: string): TreeNode | null {
    const tokens = data.split(",");
    let index = 0;
    const read = (): TreeNode | null => {
      const token = tokens[index++];
      if (token === "#") {
        return null;
      }
      return new TreeNode(Number(token), read(), read());
    };
    return read();
  }
}
