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
 * {@link UpdateContextModelResponseBody} extends {@link TeaModel}
 *
 * <p>UpdateContextModelResponseBody</p>
 */
public class UpdateContextModelResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("description")
    private String description;

    @com.aliyun.core.annotation.NameInMap("displayName")
    private String displayName;

    @com.aliyun.core.annotation.NameInMap("name")
    private String name;

    @com.aliyun.core.annotation.NameInMap("sources")
    private java.util.Map<String, java.util.List<String>> sources;

    @com.aliyun.core.annotation.NameInMap("updatedAt")
    private String updatedAt;

    private UpdateContextModelResponseBody(Builder builder) {
        this.description = builder.description;
        this.displayName = builder.displayName;
        this.name = builder.name;
        this.sources = builder.sources;
        this.updatedAt = builder.updatedAt;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static UpdateContextModelResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return description
     */
    public String getDescription() {
        return this.description;
    }

    /**
     * @return displayName
     */
    public String getDisplayName() {
        return this.displayName;
    }

    /**
     * @return name
     */
    public String getName() {
        return this.name;
    }

    /**
     * @return sources
     */
    public java.util.Map<String, java.util.List<String>> getSources() {
        return this.sources;
    }

    /**
     * @return updatedAt
     */
    public String getUpdatedAt() {
        return this.updatedAt;
    }

    public static final class Builder {
        private String description; 
        private String displayName; 
        private String name; 
        private java.util.Map<String, java.util.List<String>> sources; 
        private String updatedAt; 

        private Builder() {
        } 

        private Builder(UpdateContextModelResponseBody model) {
            this.description = model.description;
            this.displayName = model.displayName;
            this.name = model.name;
            this.sources = model.sources;
            this.updatedAt = model.updatedAt;
        } 

        /**
         * <p>The updated model description. The maximum length is 1,024 characters. If the description field is not passed in this request, the original value is returned. If the field is cleared, an empty string &quot;&quot; is returned.</p>
         * 
         * <strong>example:</strong>
         * <p>End-to-end coverage from order creation to payment</p>
         */
        public Builder description(String description) {
            this.description = description;
            return this;
        }

        /**
         * <p>The updated display name. If the displayName field is not passed in this request, the original value is returned. If the field is not set, an empty string &quot;&quot; is returned.</p>
         * 
         * <strong>example:</strong>
         * <p>Order analysis model</p>
         */
        public Builder displayName(String displayName) {
            this.displayName = displayName;
            return this;
        }

        /**
         * <p>The identifier of the context model, which is the same as the name in the request path. The identifier is unique under the same Alibaba Cloud account and cannot be modified after creation.</p>
         * 
         * <strong>example:</strong>
         * <p>orders</p>
         */
        public Builder name(String name) {
            this.name = name;
            return this;
        }

        /**
         * <p>The updated sources referenced by the model. The structure is the same as that in the request. If the sources field is not passed in this request, the original value is returned. If no sources are referenced, an empty object <code>{}</code> is returned.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;cn-hangzhou-app-logs&quot;: [&quot;*&quot;], &quot;cn-hangzhou-order-logs&quot;: [&quot;accesslog&quot;, &quot;errorlog&quot;]}</p>
         */
        public Builder sources(java.util.Map<String, java.util.List<String>> sources) {
            this.sources = sources;
            return this;
        }

        /**
         * <p>The time when the model was last updated. The time is in RFC 3339 UTC format, such as 2026-07-09T05:33:37Z. This field is updated after the display name, description, or sources are modified.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-07-09T05:33:37Z</p>
         */
        public Builder updatedAt(String updatedAt) {
            this.updatedAt = updatedAt;
            return this;
        }

        public UpdateContextModelResponseBody build() {
            return new UpdateContextModelResponseBody(this);
        } 

    } 

}
