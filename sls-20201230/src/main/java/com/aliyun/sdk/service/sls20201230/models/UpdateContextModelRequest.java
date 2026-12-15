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
 * {@link UpdateContextModelRequest} extends {@link RequestModel}
 *
 * <p>UpdateContextModelRequest</p>
 */
public class UpdateContextModelRequest extends Request {
    @com.aliyun.core.annotation.Path
    @com.aliyun.core.annotation.NameInMap("name")
    private String name;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("description")
    private String description;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("displayName")
    private String displayName;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("sources")
    private java.util.Map<String, java.util.List<String>> sources;

    private UpdateContextModelRequest(Builder builder) {
        super(builder);
        this.name = builder.name;
        this.description = builder.description;
        this.displayName = builder.displayName;
        this.sources = builder.sources;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static UpdateContextModelRequest create() {
        return builder().build();
    }

@Override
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
     * @return sources
     */
    public java.util.Map<String, java.util.List<String>> getSources() {
        return this.sources;
    }

    public static final class Builder extends Request.Builder<UpdateContextModelRequest, Builder> {
        private String name; 
        private String description; 
        private String displayName; 
        private java.util.Map<String, java.util.List<String>> sources; 

        private Builder() {
            super();
        } 

        private Builder(UpdateContextModelRequest request) {
            super(request);
            this.name = request.name;
            this.description = request.description;
            this.displayName = request.displayName;
            this.sources = request.sources;
        } 

        /**
         * <p>The identifier of the context model to be updated. This value is obtained from the request path /context-models/{name} and must be the name of an existing model under the current account. Only uppercase and lowercase letters, digits, underscores (_), and hyphens (-) are supported. If the model does not exist, a 404 error is returned. The model identifier itself cannot be modified.</p>
         * 
         * <strong>example:</strong>
         * <p>orders</p>
         */
        public Builder name(String name) {
            this.putPathParameter("name", name);
            this.name = name;
            return this;
        }

        /**
         * <p>The model description. If this field is not passed, the original value is retained.</p>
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
         * <p>The display name. The maximum length is 256 characters, and Chinese characters are supported. <strong>If this field is not passed, the original value is retained</strong>. If an empty string is explicitly passed, the field is cleared.</p>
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
         * <p>The referenced sources. The keys are project names, so the same project does not appear repeatedly. The values are arrays of selected Logstore names under the project. The structure is exactly the same as that used during creation: <code>[&quot;*&quot;]</code> indicates all Logstores under the project. Otherwise, it is a list of exact Logstore names. Empty arrays <code>[]</code>, mixing <code>[&quot;*&quot;]</code> with specific names, and names containing <code>*</code> are all rejected with a 400 error. <strong>If this field is not passed, the original value is retained</strong> because this operation is a partial update and only modifies the passed fields. <strong>Unlike creation, passing an empty object <code>{}</code> is rejected with a 400 error</strong>. To unbind all sources, delete the model and recreate it. Effective time: After a project or Logstore is <strong>added</strong>, the content is usually updated within a few seconds. After a project or Logstore is <strong>removed</strong>, the previously synchronized elements are retained for a period of time and cleaned up by automatic periodic synchronization. During this period, they can still be queried.</p>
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
        public UpdateContextModelRequest build() {
            return new UpdateContextModelRequest(this);
        } 

    } 

}
