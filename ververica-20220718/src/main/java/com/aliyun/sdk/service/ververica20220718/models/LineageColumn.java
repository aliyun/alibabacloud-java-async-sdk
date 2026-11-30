// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.ververica20220718.models;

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
 * {@link LineageColumn} extends {@link TeaModel}
 *
 * <p>LineageColumn</p>
 */
public class LineageColumn extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("columnName")
    private String columnName;

    @com.aliyun.core.annotation.NameInMap("columnNativeType")
    private String columnNativeType;

    @com.aliyun.core.annotation.NameInMap("columnType")
    private String columnType;

    @com.aliyun.core.annotation.NameInMap("createdAt")
    private Long createdAt;

    @com.aliyun.core.annotation.NameInMap("creator")
    private String creator;

    @com.aliyun.core.annotation.NameInMap("description")
    private String description;

    @com.aliyun.core.annotation.NameInMap("id")
    private String id;

    @com.aliyun.core.annotation.NameInMap("modifiedAt")
    private Long modifiedAt;

    @com.aliyun.core.annotation.NameInMap("modifier")
    private String modifier;

    @com.aliyun.core.annotation.NameInMap("nullable")
    private Boolean nullable;

    private LineageColumn(Builder builder) {
        this.columnName = builder.columnName;
        this.columnNativeType = builder.columnNativeType;
        this.columnType = builder.columnType;
        this.createdAt = builder.createdAt;
        this.creator = builder.creator;
        this.description = builder.description;
        this.id = builder.id;
        this.modifiedAt = builder.modifiedAt;
        this.modifier = builder.modifier;
        this.nullable = builder.nullable;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static LineageColumn create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return columnName
     */
    public String getColumnName() {
        return this.columnName;
    }

    /**
     * @return columnNativeType
     */
    public String getColumnNativeType() {
        return this.columnNativeType;
    }

    /**
     * @return columnType
     */
    public String getColumnType() {
        return this.columnType;
    }

    /**
     * @return createdAt
     */
    public Long getCreatedAt() {
        return this.createdAt;
    }

    /**
     * @return creator
     */
    public String getCreator() {
        return this.creator;
    }

    /**
     * @return description
     */
    public String getDescription() {
        return this.description;
    }

    /**
     * @return id
     */
    public String getId() {
        return this.id;
    }

    /**
     * @return modifiedAt
     */
    public Long getModifiedAt() {
        return this.modifiedAt;
    }

    /**
     * @return modifier
     */
    public String getModifier() {
        return this.modifier;
    }

    /**
     * @return nullable
     */
    public Boolean getNullable() {
        return this.nullable;
    }

    public static final class Builder {
        private String columnName; 
        private String columnNativeType; 
        private String columnType; 
        private Long createdAt; 
        private String creator; 
        private String description; 
        private String id; 
        private Long modifiedAt; 
        private String modifier; 
        private Boolean nullable; 

        private Builder() {
        } 

        private Builder(LineageColumn model) {
            this.columnName = model.columnName;
            this.columnNativeType = model.columnNativeType;
            this.columnType = model.columnType;
            this.createdAt = model.createdAt;
            this.creator = model.creator;
            this.description = model.description;
            this.id = model.id;
            this.modifiedAt = model.modifiedAt;
            this.modifier = model.modifier;
            this.nullable = model.nullable;
        } 

        /**
         * <p>The name of the column.</p>
         * 
         * <strong>example:</strong>
         * <p>name</p>
         */
        public Builder columnName(String columnName) {
            this.columnName = columnName;
            return this;
        }

        /**
         * <p>The original type of the column.</p>
         * 
         * <strong>example:</strong>
         * <p>string</p>
         */
        public Builder columnNativeType(String columnNativeType) {
            this.columnNativeType = columnNativeType;
            return this;
        }

        /**
         * <p>The column type.</p>
         * 
         * <strong>example:</strong>
         * <p>string</p>
         */
        public Builder columnType(String columnType) {
            this.columnType = columnType;
            return this;
        }

        /**
         * <p>The creation time.</p>
         * 
         * <strong>example:</strong>
         * <p>1723537978</p>
         */
        public Builder createdAt(Long createdAt) {
            this.createdAt = createdAt;
            return this;
        }

        /**
         * <p>The user that creates the column.</p>
         * 
         * <strong>example:</strong>
         * <p>userA</p>
         */
        public Builder creator(String creator) {
            this.creator = creator;
            return this;
        }

        /**
         * <p>The description.</p>
         * 
         * <strong>example:</strong>
         * <p>订单用户名称</p>
         */
        public Builder description(String description) {
            this.description = description;
            return this;
        }

        /**
         * <p>The field ID.</p>
         * 
         * <strong>example:</strong>
         * <p>123ss3</p>
         */
        public Builder id(String id) {
            this.id = id;
            return this;
        }

        /**
         * <p>The modification time.</p>
         * 
         * <strong>example:</strong>
         * <p>1723537978</p>
         */
        public Builder modifiedAt(Long modifiedAt) {
            this.modifiedAt = modifiedAt;
            return this;
        }

        /**
         * <p>The ID of the account that is used to modify the column.</p>
         * 
         * <strong>example:</strong>
         * <p>userA</p>
         */
        public Builder modifier(String modifier) {
            this.modifier = modifier;
            return this;
        }

        /**
         * <p>Indicates whether the value is nullable.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        public Builder nullable(Boolean nullable) {
            this.nullable = nullable;
            return this;
        }

        public LineageColumn build() {
            return new LineageColumn(this);
        } 

    } 

}
