// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.dlfnext20250310.models;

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
 * {@link CleanRoomAssetColumn} extends {@link TeaModel}
 *
 * <p>CleanRoomAssetColumn</p>
 */
public class CleanRoomAssetColumn extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("name")
    private String name;

    @com.aliyun.core.annotation.NameInMap("type")
    private String type;

    private CleanRoomAssetColumn(Builder builder) {
        this.name = builder.name;
        this.type = builder.type;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static CleanRoomAssetColumn create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return name
     */
    public String getName() {
        return this.name;
    }

    /**
     * @return type
     */
    public String getType() {
        return this.type;
    }

    public static final class Builder {
        private String name; 
        private String type; 

        private Builder() {
        } 

        private Builder(CleanRoomAssetColumn model) {
            this.name = model.name;
            this.type = model.type;
        } 

        /**
         * <p>The name of the field in the source table.</p>
         * 
         * <strong>example:</strong>
         * <p>user_id</p>
         */
        public Builder name(String name) {
            this.name = name;
            return this;
        }

        /**
         * <p>The data type string of the field in the source table, such as STRING, BIGINT, INT, or DOUBLE.</p>
         * 
         * <strong>example:</strong>
         * <p>STRING</p>
         */
        public Builder type(String type) {
            this.type = type;
            return this;
        }

        public CleanRoomAssetColumn build() {
            return new CleanRoomAssetColumn(this);
        } 

    } 

}
