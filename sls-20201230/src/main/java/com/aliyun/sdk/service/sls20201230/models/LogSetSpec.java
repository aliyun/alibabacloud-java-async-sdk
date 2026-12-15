// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.sls20201230.models;

import com.aliyun.sdk.gateway.sls.*;
import darabonba.core.*;
import darabonba.core.async.*;
import darabonba.core.sync.*;
import darabonba.core.client.*;
import darabonba.core.RequestModel;
import darabonba.core.TeaModel;
import com.aliyun.sdk.gateway.sls.models.*;

/**
 * 
 * {@link LogSetSpec} extends {@link TeaModel}
 *
 * <p>LogSetSpec</p>
 */
public class LogSetSpec extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("default_order")
    private String defaultOrder;

    @com.aliyun.core.annotation.NameInMap("fields")
    private java.util.List<FieldSpec> fields;

    @com.aliyun.core.annotation.NameInMap("hidden_fields")
    private java.util.List<String> hiddenFields;

    @com.aliyun.core.annotation.NameInMap("name_fields")
    private java.util.List<String> nameFields;

    @com.aliyun.core.annotation.NameInMap("ordered_fields")
    private java.util.List<String> orderedFields;

    @com.aliyun.core.annotation.NameInMap("tag_fields")
    private java.util.List<String> tagFields;

    @com.aliyun.core.annotation.NameInMap("time_field")
    private String timeField;

    private LogSetSpec(Builder builder) {
        this.defaultOrder = builder.defaultOrder;
        this.fields = builder.fields;
        this.hiddenFields = builder.hiddenFields;
        this.nameFields = builder.nameFields;
        this.orderedFields = builder.orderedFields;
        this.tagFields = builder.tagFields;
        this.timeField = builder.timeField;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static LogSetSpec create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return defaultOrder
     */
    public String getDefaultOrder() {
        return this.defaultOrder;
    }

    /**
     * @return fields
     */
    public java.util.List<FieldSpec> getFields() {
        return this.fields;
    }

    /**
     * @return hiddenFields
     */
    public java.util.List<String> getHiddenFields() {
        return this.hiddenFields;
    }

    /**
     * @return nameFields
     */
    public java.util.List<String> getNameFields() {
        return this.nameFields;
    }

    /**
     * @return orderedFields
     */
    public java.util.List<String> getOrderedFields() {
        return this.orderedFields;
    }

    /**
     * @return tagFields
     */
    public java.util.List<String> getTagFields() {
        return this.tagFields;
    }

    /**
     * @return timeField
     */
    public String getTimeField() {
        return this.timeField;
    }

    public static final class Builder {
        private String defaultOrder; 
        private java.util.List<FieldSpec> fields; 
        private java.util.List<String> hiddenFields; 
        private java.util.List<String> nameFields; 
        private java.util.List<String> orderedFields; 
        private java.util.List<String> tagFields; 
        private String timeField; 

        private Builder() {
        } 

        private Builder(LogSetSpec model) {
            this.defaultOrder = model.defaultOrder;
            this.fields = model.fields;
            this.hiddenFields = model.hiddenFields;
            this.nameFields = model.nameFields;
            this.orderedFields = model.orderedFields;
            this.tagFields = model.tagFields;
            this.timeField = model.timeField;
        } 

        /**
         * <p>The default sort direction. Valid values:</p>
         * <ul>
         * <li>asc: ascending order.</li>
         * <li>desc: descending order.</li>
         * </ul>
         * <p>Default value: asc.</p>
         * 
         * <strong>example:</strong>
         * <p>asc</p>
         */
        public Builder defaultOrder(String defaultOrder) {
            this.defaultOrder = defaultOrder;
            return this;
        }

        /**
         * <p>The list of fields.</p>
         */
        public Builder fields(java.util.List<FieldSpec> fields) {
            this.fields = fields;
            return this;
        }

        /**
         * <p>The list of hidden fields. These fields are not displayed in the interface by default.</p>
         */
        public Builder hiddenFields(java.util.List<String> hiddenFields) {
            this.hiddenFields = hiddenFields;
            return this;
        }

        /**
         * <p>The list of Displayed Fields, in sorting order by display priority.</p>
         */
        public Builder nameFields(java.util.List<String> nameFields) {
            this.nameFields = nameFields;
            return this;
        }

        /**
         * <p>The list of sort fields, used for default sorting.</p>
         */
        public Builder orderedFields(java.util.List<String> orderedFields) {
            this.orderedFields = orderedFields;
            return this;
        }

        /**
         * <p>The list of tag fields. Tag fields are aggregated together for display and analysis by default.</p>
         */
        public Builder tagFields(java.util.List<String> tagFields) {
            this.tagFields = tagFields;
            return this;
        }

        /**
         * <p>The name of the time field. The field must be of the timestamp type and supports seconds, milliseconds, microseconds, and nanoseconds.</p>
         * 
         * <strong>example:</strong>
         * <p>time</p>
         */
        public Builder timeField(String timeField) {
            this.timeField = timeField;
            return this;
        }

        public LogSetSpec build() {
            return new LogSetSpec(this);
        } 

    } 

}
