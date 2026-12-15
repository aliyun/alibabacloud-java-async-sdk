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
 * {@link CreateContextModelRequest} extends {@link RequestModel}
 *
 * <p>CreateContextModelRequest</p>
 */
public class CreateContextModelRequest extends Request {
    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("description")
    private String description;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("displayName")
    private String displayName;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("name")
    @com.aliyun.core.annotation.Validation(required = true)
    private String name;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("sources")
    private java.util.Map<String, java.util.List<String>> sources;

    private CreateContextModelRequest(Builder builder) {
        super(builder);
        this.description = builder.description;
        this.displayName = builder.displayName;
        this.name = builder.name;
        this.sources = builder.sources;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static CreateContextModelRequest create() {
        return builder().build();
    }

@Override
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

    public static final class Builder extends Request.Builder<CreateContextModelRequest, Builder> {
        private String description; 
        private String displayName; 
        private String name; 
        private java.util.Map<String, java.util.List<String>> sources; 

        private Builder() {
            super();
        } 

        private Builder(CreateContextModelRequest request) {
            super(request);
            this.description = request.description;
            this.displayName = request.displayName;
            this.name = request.name;
            this.sources = request.sources;
        } 

        /**
         * <p>The model description, which is used for explanatory text. For short titles displayed in the UI, use <code>displayName</code>.</p>
         * 
         * <strong>example:</strong>
         * <p>End-to-end coverage from order creation to payment</p>
         */
        public Builder description(String description) {
            this.putBodyParameter("description", description);
            this.description = description;
            return this;
        }

        /**
         * <p>The display name, which serves as a short title for UI display. It can contain Chinese characters, spaces, and punctuation marks, with a maximum length of 256 characters (counted by characters, not bytes). If this parameter is not specified or is left empty, it indicates that the display name is not set. In this case, the API returns an empty string <code>&quot;&quot;</code> (it is not backfilled as <code>name</code>). For display purposes, it can fall back to <code>displayName || name</code>.</p>
         * 
         * <strong>example:</strong>
         * <p>Order analysis model</p>
         */
        public Builder displayName(String displayName) {
            this.putBodyParameter("displayName", displayName);
            this.displayName = displayName;
            return this;
        }

        /**
         * <p>The identifier of the context model. It supports only uppercase and lowercase letters, digits, underscores (_), and hyphens (-), and cannot exceed 64 characters in length. It must be unique within the same Alibaba Cloud account and cannot be modified after creation. All other context model API operations use this name to locate the resource.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>orders</p>
         */
        public Builder name(String name) {
            this.putBodyParameter("name", name);
            this.name = name;
            return this;
        }

        /**
         * <p>The referenced sources. The key is the project name (so the same project does not appear repeatedly), and the value is an array of selected Logstore names under the project. <code>[&quot;*&quot;]</code> indicates all Logstores under the project. Otherwise, it is an exact list of Logstore names. Note: An empty array <code>[]</code> is rejected (400). To select all, you must explicitly specify <code>[&quot;*&quot;]</code> to prevent an accidentally passed empty set from being expanded to all Logstores. <code>[&quot;*&quot;]</code> cannot be mixed with specific Logstore names (400). Wildcard or prefix matching is not supported. Names containing <code>*</code> are rejected (400). If this field is not specified, no sources are referenced.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;cn-hangzhou-app-logs&quot;: [&quot;*&quot;], &quot;cn-hangzhou-order-logs&quot;: [&quot;accesslog&quot;, &quot;errorlog&quot;]}</p>
         */
        public Builder sources(java.util.Map<String, java.util.List<String>> sources) {
            this.putBodyParameter("sources", sources);
            this.sources = sources;
            return this;
        }

        @Override
        public CreateContextModelRequest build() {
            return new CreateContextModelRequest(this);
        } 

    } 

}
