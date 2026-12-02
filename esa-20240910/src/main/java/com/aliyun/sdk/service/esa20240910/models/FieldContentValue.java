// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.esa20240910.models;

import com.aliyun.sdk.gateway.pop.*;
import darabonba.core.*;
import darabonba.core.async.*;
import darabonba.core.sync.*;
import darabonba.core.client.*;
import darabonba.core.RequestModel;
import darabonba.core.TeaModel;
import com.aliyun.sdk.gateway.pop.models.*;

/**
 * 
 * {@link FieldContentValue} extends {@link TeaModel}
 *
 * <p>FieldContentValue</p>
 */
public class FieldContentValue extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("SortOrder")
    private Long sortOrder;

    @com.aliyun.core.annotation.NameInMap("FieldList")
    private java.util.List<FieldList> fieldList;

    private FieldContentValue(Builder builder) {
        this.sortOrder = builder.sortOrder;
        this.fieldList = builder.fieldList;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static FieldContentValue create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return sortOrder
     */
    public Long getSortOrder() {
        return this.sortOrder;
    }

    /**
     * @return fieldList
     */
    public java.util.List<FieldList> getFieldList() {
        return this.fieldList;
    }

    public static final class Builder {
        private Long sortOrder; 
        private java.util.List<FieldList> fieldList; 

        private Builder() {
        } 

        private Builder(FieldContentValue model) {
            this.sortOrder = model.sortOrder;
            this.fieldList = model.fieldList;
        } 

        /**
         * <p>The sort order of the fields.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder sortOrder(Long sortOrder) {
            this.sortOrder = sortOrder;
            return this;
        }

        /**
         * <p>The list of fields.</p>
         */
        public Builder fieldList(java.util.List<FieldList> fieldList) {
            this.fieldList = fieldList;
            return this;
        }

        public FieldContentValue build() {
            return new FieldContentValue(this);
        } 

    } 

    /**
     * 
     * {@link FieldContentValue} extends {@link TeaModel}
     *
     * <p>FieldContentValue</p>
     */
    public static class FieldList extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("FieldName")
        private String fieldName;

        @com.aliyun.core.annotation.NameInMap("Description")
        private String description;

        @com.aliyun.core.annotation.NameInMap("DescriptionCn")
        private String descriptionCn;

        @com.aliyun.core.annotation.NameInMap("Category")
        private String category;

        @com.aliyun.core.annotation.NameInMap("DataType")
        private String dataType;

        @com.aliyun.core.annotation.NameInMap("SortOrder")
        private Long sortOrder;

        @com.aliyun.core.annotation.NameInMap("IsDefault")
        private Boolean isDefault;

        @com.aliyun.core.annotation.NameInMap("IsSupported")
        private Boolean isSupported;

        private FieldList(Builder builder) {
            this.fieldName = builder.fieldName;
            this.description = builder.description;
            this.descriptionCn = builder.descriptionCn;
            this.category = builder.category;
            this.dataType = builder.dataType;
            this.sortOrder = builder.sortOrder;
            this.isDefault = builder.isDefault;
            this.isSupported = builder.isSupported;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static FieldList create() {
            return builder().build();
        }

        /**
         * @return fieldName
         */
        public String getFieldName() {
            return this.fieldName;
        }

        /**
         * @return description
         */
        public String getDescription() {
            return this.description;
        }

        /**
         * @return descriptionCn
         */
        public String getDescriptionCn() {
            return this.descriptionCn;
        }

        /**
         * @return category
         */
        public String getCategory() {
            return this.category;
        }

        /**
         * @return dataType
         */
        public String getDataType() {
            return this.dataType;
        }

        /**
         * @return sortOrder
         */
        public Long getSortOrder() {
            return this.sortOrder;
        }

        /**
         * @return isDefault
         */
        public Boolean getIsDefault() {
            return this.isDefault;
        }

        /**
         * @return isSupported
         */
        public Boolean getIsSupported() {
            return this.isSupported;
        }

        public static final class Builder {
            private String fieldName; 
            private String description; 
            private String descriptionCn; 
            private String category; 
            private String dataType; 
            private Long sortOrder; 
            private Boolean isDefault; 
            private Boolean isSupported; 

            private Builder() {
            } 

            private Builder(FieldList model) {
                this.fieldName = model.fieldName;
                this.description = model.description;
                this.descriptionCn = model.descriptionCn;
                this.category = model.category;
                this.dataType = model.dataType;
                this.sortOrder = model.sortOrder;
                this.isDefault = model.isDefault;
                this.isSupported = model.isSupported;
            } 

            /**
             * <p>The field name.</p>
             * 
             * <strong>example:</strong>
             * <p>ClientIp</p>
             */
            public Builder fieldName(String fieldName) {
                this.fieldName = fieldName;
                return this;
            }

            /**
             * <p>The English description of the field.</p>
             * 
             * <strong>example:</strong>
             * <p>IP address of the client.</p>
             */
            public Builder description(String description) {
                this.description = description;
                return this;
            }

            /**
             * <p>The Chinese description of the field.</p>
             * 
             * <strong>example:</strong>
             * <p>IP</p>
             */
            public Builder descriptionCn(String descriptionCn) {
                this.descriptionCn = descriptionCn;
                return this;
            }

            /**
             * <p>The category to which the field belongs.</p>
             * 
             * <strong>example:</strong>
             * <p>Client</p>
             */
            public Builder category(String category) {
                this.category = category;
                return this;
            }

            /**
             * <p>The data type of the field.</p>
             * 
             * <strong>example:</strong>
             * <p>String</p>
             */
            public Builder dataType(String dataType) {
                this.dataType = dataType;
                return this;
            }

            /**
             * <p>The sort order of the field in the response.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder sortOrder(Long sortOrder) {
                this.sortOrder = sortOrder;
                return this;
            }

            /**
             * <p>Specifies whether the field is provided by default.</p>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder isDefault(Boolean isDefault) {
                this.isDefault = isDefault;
                return this;
            }

            /**
             * <p>Specifies whether the user plan supports the field.</p>
             * 
             * <strong>example:</strong>
             * <p>false</p>
             */
            public Builder isSupported(Boolean isSupported) {
                this.isSupported = isSupported;
                return this;
            }

            public FieldList build() {
                return new FieldList(this);
            } 

        } 

    }
}
