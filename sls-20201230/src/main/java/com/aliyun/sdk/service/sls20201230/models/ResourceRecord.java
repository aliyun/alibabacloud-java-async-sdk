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
 * {@link ResourceRecord} extends {@link TeaModel}
 *
 * <p>ResourceRecord</p>
 */
public class ResourceRecord extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("createTime")
    private Long createTime;

    @com.aliyun.core.annotation.NameInMap("id")
    private String id;

    @com.aliyun.core.annotation.NameInMap("lastModifyTime")
    private Long lastModifyTime;

    @com.aliyun.core.annotation.NameInMap("tag")
    private String tag;

    @com.aliyun.core.annotation.NameInMap("value")
    @com.aliyun.core.annotation.Validation(required = true)
    private String value;

    private ResourceRecord(Builder builder) {
        this.createTime = builder.createTime;
        this.id = builder.id;
        this.lastModifyTime = builder.lastModifyTime;
        this.tag = builder.tag;
        this.value = builder.value;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ResourceRecord create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return createTime
     */
    public Long getCreateTime() {
        return this.createTime;
    }

    /**
     * @return id
     */
    public String getId() {
        return this.id;
    }

    /**
     * @return lastModifyTime
     */
    public Long getLastModifyTime() {
        return this.lastModifyTime;
    }

    /**
     * @return tag
     */
    public String getTag() {
        return this.tag;
    }

    /**
     * @return value
     */
    public String getValue() {
        return this.value;
    }

    public static final class Builder {
        private Long createTime; 
        private String id; 
        private Long lastModifyTime; 
        private String tag; 
        private String value; 

        private Builder() {
        } 

        private Builder(ResourceRecord model) {
            this.createTime = model.createTime;
            this.id = model.id;
            this.lastModifyTime = model.lastModifyTime;
            this.tag = model.tag;
            this.value = model.value;
        } 

        /**
         * <p>The record creation time, a UNIX timestamp in seconds. This field is returned only in responses.</p>
         * 
         * <strong>example:</strong>
         * <p>1787800000</p>
         */
        public Builder createTime(Long createTime) {
            this.createTime = createTime;
            return this;
        }

        /**
         * <p>The record ID. If this field is not specified during creation or batch write, the server automatically generates it. If specified, the provided ID is used.</p>
         * 
         * <strong>example:</strong>
         * <p>record-001</p>
         */
        public Builder id(String id) {
            this.id = id;
            return this;
        }

        /**
         * <p>The record last modification time, a UNIX timestamp in seconds. This field is returned only in responses.</p>
         * 
         * <strong>example:</strong>
         * <p>1787803600</p>
         */
        public Builder lastModifyTime(Long lastModifyTime) {
            this.lastModifyTime = lastModifyTime;
            return this;
        }

        /**
         * <p>The record tag.</p>
         * 
         * <strong>example:</strong>
         * <p>production</p>
         */
        public Builder tag(String tag) {
            this.tag = tag;
            return this;
        }

        /**
         * <p>The record content, which is a string encoded from a JSON object.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;key&quot;:&quot;value&quot;}</p>
         */
        public Builder value(String value) {
            this.value = value;
            return this;
        }

        public ResourceRecord build() {
            return new ResourceRecord(this);
        } 

    } 

}
