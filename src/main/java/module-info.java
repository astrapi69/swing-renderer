/**
 * The MIT License
 *
 * Copyright (C) 2021 Asterios Raptis
 *
 * Permission is hereby granted, free of charge, to any person obtaining a copy of this software and
 * associated documentation files (the "Software"), to deal in the Software without restriction,
 * including without limitation the rights to use, copy, modify, merge, publish, distribute,
 * sublicense, and/or sell copies of the Software, and to permit persons to whom the Software is
 * furnished to do so, subject to the following conditions:
 *
 * The above copyright notice and this permission notice shall be included in all copies or
 * substantial portions of the Software.
 *
 * THE SOFTWARE IS PROVIDED "AS IS", WITHOUT WARRANTY OF ANY KIND, EXPRESS OR IMPLIED, INCLUDING BUT
 * NOT LIMITED TO THE WARRANTIES OF MERCHANTABILITY, FITNESS FOR A PARTICULAR PURPOSE AND
 * NONINFRINGEMENT. IN NO EVENT SHALL THE AUTHORS OR COPYRIGHT HOLDERS BE LIABLE FOR ANY CLAIM,
 * DAMAGES OR OTHER LIABILITY, WHETHER IN AN ACTION OF CONTRACT, TORT OR OTHERWISE, ARISING FROM,
 * OUT OF OR IN CONNECTION WITH THE SOFTWARE OR THE USE OR OTHER DEALINGS IN THE SOFTWARE.
 */
module swing.renderer.main
{
	requires static lombok;
	requires java.desktop;
	requires component.model.main;
	requires io.github.astrapisixtynine.data.api;
	requires io.github.astrapisixtynine.design.patterns.visitor;
	requires io.github.astrapisixtynine.gen.tree;
	requires io.github.astrapisixtynine.tree.api;
	requires org.apache.commons.lang3;
	requires icon.img.extensions;
	requires io.github.astrapisixtynine.swing.base.components;

	exports io.github.astrapi69.swing.renderer.tree;
	exports io.github.astrapi69.swing.renderer.tree.renderer;
	exports io.github.astrapi69.swing.renderer.tree.renderer.label;
	exports io.github.astrapi69.swing.renderer.tree.renderer.list;
	exports io.github.astrapi69.swing.renderer.tree.renderer.model;
	exports io.github.astrapi69.swing.renderer.tree.renderer.state;
}