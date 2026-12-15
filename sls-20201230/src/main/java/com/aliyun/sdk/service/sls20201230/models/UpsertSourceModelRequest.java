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
 * {@link UpsertSourceModelRequest} extends {@link RequestModel}
 *
 * <p>UpsertSourceModelRequest</p>
 */
public class UpsertSourceModelRequest extends Request {
    @com.aliyun.core.annotation.Host
    @com.aliyun.core.annotation.NameInMap("project")
    private String project;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("elements")
    private java.util.List<java.util.Map<String, ?>> elements;

    private UpsertSourceModelRequest(Builder builder) {
        super(builder);
        this.project = builder.project;
        this.elements = builder.elements;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static UpsertSourceModelRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return project
     */
    public String getProject() {
        return this.project;
    }

    /**
     * @return elements
     */
    public java.util.List<java.util.Map<String, ?>> getElements() {
        return this.elements;
    }

    public static final class Builder extends Request.Builder<UpsertSourceModelRequest, Builder> {
        private String project; 
        private java.util.List<java.util.Map<String, ?>> elements; 

        private Builder() {
            super();
        } 

        private Builder(UpsertSourceModelRequest request) {
            super(request);
            this.project = request.project;
            this.elements = request.elements;
        } 

        /**
         * <p>The project name. A model belongs to a project. Each project corresponds to one model.</p>
         * 
         * <strong>example:</strong>
         * <p>my-project</p>
         */
        public Builder project(String project) {
            this.putHostParameter("project", project);
            this.project = project;
            return this;
        }

        /**
         * <p>The list of elements to create or update. Elements with the exact same type, domain, and name are replaced entirely rather than merged field by field. This operation only writes elements and does not delete any elements.</p>
         * 
         * <strong>example:</strong>
         * <p>[{
         *     &quot;kind&quot;: &quot;log_set&quot;,
         *     &quot;metadata&quot;: {
         *         &quot;name&quot;: &quot;orders_log&quot;,
         *         &quot;domain&quot;: &quot;sls&quot;
         *     }
         * }]</p>
         */
        public Builder elements(java.util.List<java.util.Map<String, ?>> elements) {
            this.putBodyParameter("elements", elements);
            this.elements = elements;
            return this;
        }

        @Override
        public UpsertSourceModelRequest build() {
            return new UpsertSourceModelRequest(this);
        } 

    } 

}
