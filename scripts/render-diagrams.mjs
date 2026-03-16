import { renderMermaidSVG } from 'beautiful-mermaid';
import { readFileSync, writeFileSync, mkdirSync, readdirSync } from 'fs';
import { join, basename } from 'path';
import { fileURLToPath } from 'url';

const __dirname = fileURLToPath(new URL('.', import.meta.url));
const inputDir = join(__dirname, 'diagrams');
const outputDir = join(__dirname, '..', 'docs', 'diagrams');

mkdirSync(outputDir, { recursive: true });

const files = readdirSync(inputDir)
  .filter(f => f.endsWith('.mermaid'))
  .sort();

let hasError = false;

for (const file of files) {
  const inputPath = join(inputDir, file);
  const outputName = basename(file, '.mermaid') + '.svg';
  const outputPath = join(outputDir, outputName);

  try {
    const source = readFileSync(inputPath, 'utf8');
    const svg = await renderMermaidSVG(source, { theme: 'tokyo-night' });
    writeFileSync(outputPath, svg);
    console.log(`✓ ${file} → docs/diagrams/${outputName}`);
  } catch (err) {
    console.error(`✗ Failed to render ${file}: ${err.message}`);
    hasError = true;
  }
}

if (hasError) {
  process.exit(1);
}
