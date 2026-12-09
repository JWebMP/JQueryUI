package com.jwebmp.plugins.jqueryui.dialog.options;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.jwebmp.core.base.ComponentHierarchyBase;
import com.jwebmp.core.base.interfaces.IComponentHierarchyBase;
import com.jwebmp.core.htmlbuilder.javascript.JavaScriptPart;
import com.jwebmp.plugins.jqueryui.position.options.PositionOptions;

import jakarta.validation.constraints.NotNull;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * The options available for the JQuery Dialog feature
 *
 * @author mmagon
 */
public class JQUIDialogOptions<J extends JQUIDialogOptions<J>> extends JavaScriptPart<J> {
    /**
     * The component to append to
     */
    private IComponentHierarchyBase<?, ?> appendTo;
    /**
     * If the component should auto open
     */
    private Boolean autoOpen;
    /**
     * The buttons on the widget
     */
    private List<IComponentHierarchyBase<?, ?>> buttons;
    /**
     * if it should close on esc key
     */
    private Boolean closeOnEscape;
    /**
     * the text for the close item
     */
    private String closeText;
    /**
     * The class for the dialog. It is rendered as the {@code ui-dialog} entry of the classes option because jQuery UI 1.14
     * only honours the removed dialogClass option when its backward compatibility switch is on.
     */
    @JsonIgnore
    private String dialogClass;
    /**
     * The classes option: widget part to the extra classes it gets
     */
    private Map<String, String> classes;
    /**
     * if the dialog is draggable
     */
    private Boolean draggable;
    /**
     * The height of the Draggable item
     */
    private Integer height;
    /**
     * If this dialog should hide
     */
    private Boolean hide;
    /**
     * The maximum height for this dialog
     */
    private Integer maxHeight;
    /**
     * The maximum width for this dialog
     */
    private Integer maxWidth;
    /**
     * The minimum height for this dialog
     */
    private Integer minHeight;
    /**
     * The minimum width for this dialog
     */
    private Integer minWidth;
    /**
     * If the dialog is a modal
     */
    private Boolean modal;
    /**
     * the position of the modal
     */
    private PositionOptions<?> positionOptions;
    /**
     * If the modal is resiable
     */
    private Boolean resizable;
    /**
     * Show the dialog
     */
    private Boolean show;
    /**
     * The title of the dialog
     */
    private String title;
    /**
     * The width of the dialog
     */
    private Integer width;

    /**
     * Which element the dialog (and overlay, if modal) should be appended to.
     *
     * @return
     */
    public IComponentHierarchyBase<?, ?> getAppendTo() {
        return appendTo;
    }

    /**
     * Which element the dialog (and overlay, if modal) should be appended to.
     *
     * @param appendTo
     */
    @SuppressWarnings("unchecked")
    @NotNull
    public J setAppendTo(IComponentHierarchyBase<?, ?> appendTo) {
        this.appendTo = appendTo;
        return (J) this;
    }

    /**
     * If set to true, the dialog will automatically open upon initialization. If false, the dialog will stay hidden until the open()
     * method is called.
     *
     * @return
     */
    public Boolean getAutoOpen() {
        return autoOpen;
    }

    /**
     * If set to true, the dialog will automatically open upon initialization. If false, the dialog will stay hidden until the open()
     * method is called.
     *
     * @param autoOpen
     */
    @SuppressWarnings("unchecked")
    @NotNull
    public J setAutoOpen(Boolean autoOpen) {
        this.autoOpen = autoOpen;
        return (J) this;
    }

    /**
     * Specifies whether the dialog should close when it has focus and the user presses the escape (ESC) key.
     *
     * @return
     */
    public Boolean getCloseOnEscape() {
        return closeOnEscape;
    }

    /**
     * Specifies whether the dialog should close when it has focus and the user presses the escape (ESC) key.
     *
     * @param closeOnEscape
     */
    @SuppressWarnings("unchecked")
    @NotNull
    public J setCloseOnEscape(Boolean closeOnEscape) {
        this.closeOnEscape = closeOnEscape;
        return (J) this;
    }

    /**
     * Specifies the text for the close button. Note that the close text is visibly hidden when using a standard theme
     *
     * @return
     */
    public String getCloseText() {
        return closeText;
    }

    /**
     * Specifies the text for the close button. Note that the close text is visibly hidden when using a standard theme
     *
     * @param closeText
     */
    @SuppressWarnings("unchecked")
    @NotNull
    public J setCloseText(String closeText) {
        this.closeText = closeText;
        return (J) this;
    }

    /**
     * The specified class name(s) will be added to the dialog, for additional theming.
     *
     * @return
     */
    public String getDialogClass() {
        return dialogClass;
    }

    /**
     * The specified class name(s) will be added to the dialog, for additional theming.
     *
     * @param dialogClass
     */
    @SuppressWarnings("unchecked")
    @NotNull
    public J setDialogClass(String dialogClass) {
        this.dialogClass = dialogClass;
        addClasses("ui-dialog", dialogClass);
        return (J) this;
    }

    /**
     * The extra classes per widget part, for example {@code ui-dialog-titlebar}. The {@code ui-dialog} entry is what the dedicated class
     * setter sets.
     *
     * @return the classes option, null when none was set
     */
    public Map<String, String> getClasses() {
        return classes;
    }

    /**
     * Adds extra classes to one part of the widget, replacing any set for that part before.
     *
     * @param part    the widget part, for example {@code ui-dialog-titlebar}
     * @param classes the space separated classes, null or blank removes the part
     * @return this options object
     */
    @SuppressWarnings("unchecked")
    @NotNull
    public J addClasses(String part, String classes) {
        if (classes == null || classes.isBlank()) {
            if (this.classes != null) {
                this.classes.remove(part);
                if (this.classes.isEmpty()) {
                    this.classes = null;
                }
            }
        } else {
            if (this.classes == null) {
                this.classes = new LinkedHashMap<>();
            }
            this.classes.put(part, classes);
        }
        return (J) this;
    }

    /**
     * If set to true, the dialog will be draggable by the title bar. Requires the jQuery UI Draggable widget to be included.
     *
     * @return
     */
    public Boolean getDraggable() {
        return draggable;
    }

    /**
     * If set to true, the dialog will be draggable by the title bar. Requires the jQuery UI Draggable widget to be included.
     *
     * @param draggable
     */
    @SuppressWarnings("unchecked")
    @NotNull
    public J setDraggable(Boolean draggable) {
        this.draggable = draggable;
        return (J) this;
    }

    /**
     * The height of the dialog.
     *
     * @return
     */
    public Integer getHeight() {
        return height;
    }

    /**
     * The height of the dialog.
     *
     * @param height
     */
    @SuppressWarnings("unchecked")
    @NotNull
    public J setHeight(Integer height) {
        this.height = height;
        return (J) this;
    }

    /**
     * If and how to animate the hiding of the dialog.
     *
     * @return
     */
    public Boolean getHide() {
        return hide;
    }

    /**
     * If and how to animate the hiding of the dialog.
     *
     * @param hide
     */
    @SuppressWarnings("unchecked")
    @NotNull
    public J setHide(Boolean hide) {
        this.hide = hide;
        return (J) this;
    }

    /**
     * The maximum height to which the dialog can be resized, in pixels.
     *
     * @return
     */
    public Integer getMaxHeight() {
        return maxHeight;
    }

    /**
     * The maximum height to which the dialog can be resized, in pixels.
     *
     * @param maxHeight
     */
    @SuppressWarnings("unchecked")
    @NotNull
    public J setMaxHeight(Integer maxHeight) {
        this.maxHeight = maxHeight;
        return (J) this;
    }

    /**
     * The maximum width to which the dialog can be resized, in pixels.
     *
     * @return
     */
    public Integer getMaxWidth() {
        return maxWidth;
    }

    /**
     * The maximum width to which the dialog can be resized, in pixels.
     *
     * @param maxWidth
     */
    @SuppressWarnings("unchecked")
    @NotNull
    public J setMaxWidth(Integer maxWidth) {
        this.maxWidth = maxWidth;
        return (J) this;
    }

    /**
     * The minimum height to which the dialog can be resized, in pixels.
     *
     * @return
     */
    public Integer getMinHeight() {
        return minHeight;
    }

    /**
     * The minimum height to which the dialog can be resized, in pixels.
     *
     * @param minHeight
     */
    @SuppressWarnings("unchecked")
    @NotNull
    public J setMinHeight(Integer minHeight) {
        this.minHeight = minHeight;
        return (J) this;
    }

    /**
     * The minimum width to which the dialog can be resized, in pixels.
     *
     * @return
     */
    public Integer getMinWidth() {
        return minWidth;
    }

    /**
     * The minimum width to which the dialog can be resized, in pixels.
     *
     * @param minWidth
     */
    @SuppressWarnings("unchecked")
    @NotNull
    public J setMinWidth(Integer minWidth) {
        this.minWidth = minWidth;
        return (J) this;
    }

    /**
     * If set to true, the dialog will have modal behavior; other items on the page will be disabled, i.e., cannot be interacted with.
     * Modal dialogs create an overlay below the dialog but above other
     * page elements.
     *
     * @return
     */
    public Boolean getModal() {
        return modal;
    }

    /**
     * If set to true, the dialog will have modal behavior; other items on the page will be disabled, i.e., cannot be interacted with.
     * Modal dialogs create an overlay below the dialog but above other
     * page elements.
     *
     * @param modal
     */
    @SuppressWarnings("unchecked")
    @NotNull
    public J setModal(Boolean modal) {
        this.modal = modal;
        return (J) this;
    }

    /**
     * <p>
     * Specifies where the dialog should be displayed when opened. The dialog will handle collisions such that as much of the dialog is
     * visible as possible.
     * <p>
     * The of property defaults to the window, but you can specify another element to position against. You can refer to the jQuery UI
     * Position utility for more details about the available properties.
     *
     * @return
     */
    public PositionOptions<?> getPositionOptions() {
        return positionOptions;
    }

    /**
     * <p>
     * Specifies where the dialog should be displayed when opened. The dialog will handle collisions such that as much of the dialog is
     * visible as possible.
     * <p>
     * The of property defaults to the window, but you can specify another element to position against. You can refer to the jQuery UI
     * Position utility for more details about the available properties.
     *
     * @param positionOptions
     */
    @SuppressWarnings("unchecked")
    @NotNull
    public J setPositionOptions(PositionOptions<?> positionOptions) {
        this.positionOptions = positionOptions;
        return (J) this;
    }

    /**
     * If set to true, the dialog will be resizable. Requires the jQuery UI Resizable widget to be included
     *
     * @return
     */
    public Boolean getResizable() {
        return resizable;
    }

    /**
     * If set to true, the dialog will be resizable. Requires the jQuery UI Resizable widget to be included
     *
     * @param resizable
     */
    @SuppressWarnings("unchecked")
    @NotNull
    public J setResizable(Boolean resizable) {
        this.resizable = resizable;
        return (J) this;
    }

    /**
     * If and how to animate the showing of the dialog.
     *
     * @return
     */
    public Boolean getShow() {
        return show;
    }

    /**
     * If and how to animate the showing of the dialog.
     *
     * @param show
     */
    @SuppressWarnings("unchecked")
    @NotNull
    public J setShow(Boolean show) {
        this.show = show;
        return (J) this;
    }

    /**
     * Specifies the title of the dialog. If the value is null, the title attribute on the dialog source element will be used.
     *
     * @return
     */
    public String getTitle() {
        return title;
    }

    /**
     * Specifies the title of the dialog. If the value is null, the title attribute on the dialog source element will be used.
     *
     * @param title
     */
    @SuppressWarnings("unchecked")
    @NotNull
    public J setTitle(String title) {
        this.title = title;
        return (J) this;
    }

    /**
     * The width of the dialog, in pixels
     *
     * @return
     */
    public Integer getWidth() {
        return width;
    }

    /**
     * The width of the dialog, in pixels
     *
     * @param width
     */
    @SuppressWarnings("unchecked")
    @NotNull
    public J setWidth(Integer width) {
        this.width = width;
        return (J) this;
    }

    public List<IComponentHierarchyBase<?, ?>> getButtons() {
        if (buttons == null) {
            buttons = new ArrayList<>();
        }
        return buttons;
    }

    @SuppressWarnings("unchecked")
    @NotNull
    public J setButtons(List<IComponentHierarchyBase<?, ?>> buttons) {
        this.buttons = buttons;
        return (J) this;
    }
}
