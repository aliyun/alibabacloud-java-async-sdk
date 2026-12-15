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
 * {@link QueryContextModelRequest} extends {@link RequestModel}
 *
 * <p>QueryContextModelRequest</p>
 */
public class QueryContextModelRequest extends Request {
    @com.aliyun.core.annotation.Path
    @com.aliyun.core.annotation.NameInMap("name")
    private String name;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("query")
    @com.aliyun.core.annotation.Validation(required = true)
    private String query;

    private QueryContextModelRequest(Builder builder) {
        super(builder);
        this.name = builder.name;
        this.query = builder.query;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static QueryContextModelRequest create() {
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
     * @return query
     */
    public String getQuery() {
        return this.query;
    }

    public static final class Builder extends Request.Builder<QueryContextModelRequest, Builder> {
        private String name; 
        private String query; 

        private Builder() {
            super();
        } 

        private Builder(QueryContextModelRequest request) {
            super(request);
            this.name = request.name;
            this.query = request.query;
        } 

        /**
         * <p>The identifier of the context model to be queried. It is obtained from the request path /context-models/{name}/query. Only uppercase and lowercase letters, digits, underscores (_), and hyphens (-) are supported.</p>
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
         * <p>The SPL query statement. This parameter is required and cannot be an empty string. Otherwise, a 400 error is returned. It uses .umodel as the data source to query the element definitions of the model. Pipeline operations such as where, project, and limit are supported. Example: .umodel | where kind = &quot;log_set&quot; | limit 50.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>.umodel | where kind = &quot;log_set&quot; | limit 50</p>
         */
        public Builder query(String query) {
            this.putBodyParameter("query", query);
            this.query = query;
            return this;
        }

        @Override
        public QueryContextModelRequest build() {
            return new QueryContextModelRequest(this);
        } 

    } 

}
