/**
 * The MIT License
 *
 * Copyright (C) 2021 Asterios Raptis
 *
 * Permission is hereby granted, free of charge, to any person obtaining
 * a copy of this software and associated documentation files (the
 * "Software"), to deal in the Software without restriction, including
 * without limitation the rights to use, copy, modify, merge, publish,
 * distribute, sublicense, and/or sell copies of the Software, and to
 * permit persons to whom the Software is furnished to do so, subject to
 * the following conditions:
 *
 * The above copyright notice and this permission notice shall be
 * included in all copies or substantial portions of the Software.
 *
 * THE SOFTWARE IS PROVIDED "AS IS", WITHOUT WARRANTY OF ANY KIND,
 * EXPRESS OR IMPLIED, INCLUDING BUT NOT LIMITED TO THE WARRANTIES OF
 * MERCHANTABILITY, FITNESS FOR A PARTICULAR PURPOSE AND
 * NONINFRINGEMENT. IN NO EVENT SHALL THE AUTHORS OR COPYRIGHT HOLDERS BE
 * LIABLE FOR ANY CLAIM, DAMAGES OR OTHER LIABILITY, WHETHER IN AN ACTION
 * OF CONTRACT, TORT OR OTHERWISE, ARISING FROM, OUT OF OR IN CONNECTION
 * WITH THE SOFTWARE OR THE USE OR OTHER DEALINGS IN THE SOFTWARE.
 */
package io.github.astrapi69.swing.renderer.tree.renderer.state;

import java.awt.Color;
import java.util.LinkedHashMap;
import java.util.Map;

import javax.swing.Icon;
import javax.swing.JLabel;
import javax.swing.JTree;
import javax.swing.tree.DefaultTreeCellRenderer;

import org.apache.commons.lang3.StringUtils;

import io.github.astrapi69.gen.tree.BaseTreeNode;
import io.github.astrapi69.icon.ImageIconFactory;
import io.github.astrapi69.swing.renderer.tree.GenericTreeElement;

/**
 * The class {@link NewGenericBaseTreeNodeCellRenderer}
 *
 * @param <T>
 *            the type parameter
 * @param <K>
 *            the type parameter
 */
public class NewGenericBaseTreeNodeCellRenderer<T, K>
	extends
		AbstractBaseTreeNodeCellRenderer<GenericTreeElement<T>, K>
{

	/**
	 * The Icon cache map
	 */
	Map<String, Icon> iconCacheMap = new LinkedHashMap<>();

	/**
	 * {@inheritDoc}
	 */
	protected JLabel initialize(JTree tree, BaseTreeNode<GenericTreeElement<T>, K> treeNode,
		boolean selected, boolean expanded, boolean leaf, int row, boolean hasFocus)
	{
		GenericTreeElement<T> value = treeNode.getValue();
		if (value != null)
		{
			String displayValue = treeNode.getDisplayValue();
			JLabel treeLabel = newTreeLabel(tree, displayValue, selected, expanded, leaf, row,
				hasFocus);
			TreeCellRendererState renderState = TreeCellRendererState.getRenderState(
				treeNode.isLeaf(), selected, expanded, hasFocus, treeNode.hasChildren());
			Icon customTreeIcon = initializeCustomTreeIcon(value);
			Icon selectedTreeIcon = initializeSelectedTreeIcon(value);
			switch (renderState)
			{
				case LEAF :
					treeLabel.setIcon(customTreeIcon == null ? getLeafIcon() : customTreeIcon);
					break;
				case SELECTED_LEAF :
				case SELECTED_FOCUSED_LEAF :
					treeLabel.setIcon(selectedTreeIcon == null
						? customTreeIcon == null ? getLeafIcon() : customTreeIcon
						: selectedTreeIcon);
					break;
				case SELECTED_NODE :
				case SELECTED_FOCUSED_NODE :
				case SELECTED_NODE_WITH_CHILDREN :
				case SELECTED_FOCUSED_NODE_WITH_CHILDREN :
				case EXPANDED_SELECTED_NODE :
				case EXPANDED_SELECTED_FOCUSED_NODE :
				case EXPANDED_SELECTED_NODE_WITH_CHILDREN :
				case EXPANDED_SELECTED_FOCUSED_NODE_WITH_CHILDREN :
					treeLabel.setText(displayValue);
					treeLabel.setIcon(selectedTreeIcon == null
						? customTreeIcon == null ? getOpenIcon() : customTreeIcon
						: selectedTreeIcon);
					break;
				case NODE :
				case NODE_WITH_CHILDREN :
				case EXPANDED_NODE :
				case EXPANDED_NODE_WITH_CHILDREN :
				default :
					treeLabel.setText(displayValue);
					treeLabel.setIcon(customTreeIcon == null ? getOpenIcon() : customTreeIcon);
			}
			String iconPath = value.getIconPath();
			if (!value.isWithText() && iconPath != null)
			{
				treeLabel.setText("");
			}
			Color labelForeground = selected ? getSelectedLabelForeground() : getLabelForeground();
			if (labelForeground != null)
			{
				treeLabel.setForeground(labelForeground);
			}

			treeLabel.setToolTipText(displayValue);
			return treeLabel;
		}
		return super.initialize(tree, treeNode, selected, expanded, leaf, row, hasFocus);
	}

	/**
	 * Initialize custom tree icon icon.
	 *
	 * @param value
	 *            the value
	 * @return the icon of the icon path of the given value or null if the value has no icon path or
	 *         the icon path names no resource, so that the caller shows its default icon
	 */
	protected Icon initializeCustomTreeIcon(GenericTreeElement<T> value)
	{
		return loadCachedIcon(value.getIconPath());
	}

	/**
	 * Initialize selected tree icon.
	 *
	 * @param value
	 *            the value
	 * @return the icon of the selected icon path of the given value or null if the value has no
	 *         selected icon path or the path names no resource, so that the caller shows another
	 *         icon
	 */
	protected Icon initializeSelectedTreeIcon(GenericTreeElement<T> value)
	{
		return loadCachedIcon(value.getSelectedIconPath());
	}

	/**
	 * Loads the icon of the given path once and keeps the result, a path that names no resource
	 * included, so that a missing resource is not looked up again for every paint of a cell
	 *
	 * @param iconPath
	 *            the icon path
	 * @return the icon or null if the path is empty or names no resource
	 */
	private Icon loadCachedIcon(String iconPath)
	{
		if (StringUtils.isEmpty(iconPath))
		{
			return null;
		}
		if (!iconCacheMap.containsKey(iconPath))
		{
			iconCacheMap.put(iconPath, loadIcon(iconPath));
		}
		return iconCacheMap.get(iconPath);
	}

	/**
	 * Loads the icon of the given path
	 *
	 * @param iconPath
	 *            the icon path
	 * @return the icon or null if the path names no resource or the resource cannot be read as an
	 *         image
	 */
	private Icon loadIcon(String iconPath)
	{
		try
		{
			return ImageIconFactory.newImageIcon(iconPath);
		}
		catch (RuntimeException e)
		{
			return null;
		}
	}

	/**
	 * {@inheritDoc}
	 */
	public Icon getOpenIcon()
	{
		return renderer.getOpenIcon();
	}

	/**
	 * {@inheritDoc}
	 */
	public Icon getLeafIcon()
	{
		return renderer.getLeafIcon();
	}

	/**
	 * {@inheritDoc}
	 */
	public Icon getClosedIcon()
	{
		return renderer.getClosedIcon();
	}

	/**
	 * Creates the label of a tree node as the tree of the JDK draws it: with the colors of the
	 * current look and feel, and with the background of the selection, which some looks and feels
	 * leave to the label. The caller sets the icon; the one for a disabled tree is made from it,
	 * not from the icon of the look and feel
	 *
	 * @param tree
	 *            the tree
	 * @param displayValue
	 *            the text of the label
	 * @param selected
	 *            the flag if the tree node is selected
	 * @param expanded
	 *            the flag if the tree node is expanded
	 * @param leaf
	 *            the flag if the tree node is a leaf
	 * @param row
	 *            the row
	 * @param hasFocus
	 *            the flag if the tree node has the focus
	 * @return the new label
	 */
	private JLabel newTreeLabel(JTree tree, String displayValue, boolean selected, boolean expanded,
		boolean leaf, int row, boolean hasFocus)
	{
		DefaultTreeCellRenderer treeLabel = new DefaultTreeCellRenderer();
		treeLabel.getTreeCellRendererComponent(tree, "", selected, expanded, leaf, row, hasFocus);
		treeLabel.setText(displayValue);
		treeLabel.setDisabledIcon(null);
		return treeLabel;
	}

	/**
	 * Returns the color of the label if the tree node is selected. A subclass that wants another
	 * color than the look and feel overrides this method
	 *
	 * @return the color of the label if the tree node is selected, or null, as here, for the color
	 *         of the current look and feel
	 */
	protected Color getSelectedLabelForeground()
	{
		return null;
	}

	/**
	 * Returns the color of the label if the tree node is not selected. A subclass that wants
	 * another color than the look and feel overrides this method
	 *
	 * @return the color of the label if the tree node is not selected, or null, as here, for the
	 *         color of the current look and feel
	 */
	protected Color getLabelForeground()
	{
		return null;
	}
}
