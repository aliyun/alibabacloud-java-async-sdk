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
 * {@link GetContextModelResponseBody} extends {@link TeaModel}
 *
 * <p>GetContextModelResponseBody</p>
 */
public class GetContextModelResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("createdAt")
    private String createdAt;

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

    private GetContextModelResponseBody(Builder builder) {
        this.createdAt = builder.createdAt;
        this.description = builder.description;
        this.displayName = builder.displayName;
        this.name = builder.name;
        this.sources = builder.sources;
        this.updatedAt = builder.updatedAt;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetContextModelResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return createdAt
     */
    public String getCreatedAt() {
        return this.createdAt;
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
        private String createdAt; 
        private String description; 
        private String displayName; 
        private String name; 
        private java.util.Map<String, java.util.List<String>> sources; 
        private String updatedAt; 

        private Builder() {
        } 

        private Builder(GetContextModelResponseBody model) {
            this.createdAt = model.createdAt;
            this.description = model.description;
            this.displayName = model.displayName;
            this.name = model.name;
            this.sources = model.sources;
            this.updatedAt = model.updatedAt;
        } 

        /**
         * <p>The time when the model was created. The time is in RFC 3339 UTC format, such as 2026-07-09T05:33:37Z.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-07-09T05:33:37Z</p>
         */
        public Builder createdAt(String createdAt) {
            this.createdAt = createdAt;
            return this;
        }

        /**
         * <p>The description of the model. The maximum length is 1,024 characters. If no description is provided during creation or update, an empty string &quot;&quot; is returned.</p>
         * 
         * <strong>example:</strong>
         * <p>End-to-end coverage from order creation to payment</p>
         */
        public Builder description(String description) {
            this.description = description;
            return this;
        }

        /**
         * <p>The display name. If not set, an empty string &quot;&quot; is returned and the name field is not used as a fallback. When displaying the name, use the displayName || name fallback logic.</p>
         * 
         * <strong>example:</strong>
         * <p>Order analysis model</p>
         */
        public Builder displayName(String displayName) {
            this.displayName = displayName;
            return this;
        }

        /**
         * <p>The identifier of the context model. It is the same as the name in the request path. It is unique under the same Alibaba Cloud account and cannot be modified after creation.</p>
         * 
         * <strong>example:</strong>
         * <p>orders</p>
         */
        public Builder name(String name) {
            this.name = name;
            return this;
        }

        /**
         * <p>The referenced sources. The keys are project names, and the values are lists of selected Logstores under each project, which is consistent with the structure submitted during creation. [&quot;*&quot;] indicates all Logstores under the project. Otherwise, it is a list of exact Logstore names. If no sources are referenced, an empty object {} is returned.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;cn-hangzhou-app-logs&quot;: [&quot;*&quot;], &quot;cn-hangzhou-order-logs&quot;: [&quot;accesslog&quot;, &quot;errorlog&quot;]}</p>
         */
        public Builder sources(java.util.Map<String, java.util.List<String>> sources) {
            this.sources = sources;
            return this;
        }

        /**
         * <p>The time when the model was last updated. The time is in RFC 3339 UTC format, such as 2026-07-09T05:33:37Z. It is updated after the display name, description, or sources are modified.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-07-09T05:33:37Z</p>
         */
        public Builder updatedAt(String updatedAt) {
            this.updatedAt = updatedAt;
            return this;
        }

        public GetContextModelResponseBody build() {
            return new GetContextModelResponseBody(this);
        } 

    } 

}
