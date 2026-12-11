// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.starops20260428.models;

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
 * {@link ListSatelliteMachinesRequest} extends {@link RequestModel}
 *
 * <p>ListSatelliteMachinesRequest</p>
 */
public class ListSatelliteMachinesRequest extends Request {
    @com.aliyun.core.annotation.Path
    @com.aliyun.core.annotation.NameInMap("name")
    @com.aliyun.core.annotation.Validation(required = true, minLength = 1)
    private String name;

    @com.aliyun.core.annotation.Path
    @com.aliyun.core.annotation.NameInMap("satelliteId")
    @com.aliyun.core.annotation.Validation(required = true, minLength = 1)
    private String satelliteId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("maxResults")
    private Integer maxResults;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("nextToken")
    private String nextToken;

    private ListSatelliteMachinesRequest(Builder builder) {
        super(builder);
        this.name = builder.name;
        this.satelliteId = builder.satelliteId;
        this.maxResults = builder.maxResults;
        this.nextToken = builder.nextToken;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ListSatelliteMachinesRequest create() {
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
     * @return satelliteId
     */
    public String getSatelliteId() {
        return this.satelliteId;
    }

    /**
     * @return maxResults
     */
    public Integer getMaxResults() {
        return this.maxResults;
    }

    /**
     * @return nextToken
     */
    public String getNextToken() {
        return this.nextToken;
    }

    public static final class Builder extends Request.Builder<ListSatelliteMachinesRequest, Builder> {
        private String name; 
        private String satelliteId; 
        private Integer maxResults; 
        private String nextToken; 

        private Builder() {
            super();
        } 

        private Builder(ListSatelliteMachinesRequest request) {
            super(request);
            this.name = request.name;
            this.satelliteId = request.satelliteId;
            this.maxResults = request.maxResults;
            this.nextToken = request.nextToken;
        } 

        /**
         * <p>The name of the digital worker. It must start with a lowercase letter or a digit, and can contain only lowercase letters, digits, underscores (_), and hyphens (-). The name can be up to 64 characters in length.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>ops-bot</p>
         */
        public Builder name(String name) {
            this.putPathParameter("name", name);
            this.name = name;
            return this;
        }

        /**
         * <p>The ID of the environment agent (Satellite). The format is sat- followed by 16 lowercase hexadecimal characters.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>sat-0123456789abcdef</p>
         */
        public Builder satelliteId(String satelliteId) {
            this.putPathParameter("satelliteId", satelliteId);
            this.satelliteId = satelliteId;
            return this;
        }

        /**
         * <p>The maximum number of entries to return on a single page. Valid values: 1 to 500. Default value: 20.</p>
         * 
         * <strong>example:</strong>
         * <p>20</p>
         */
        public Builder maxResults(Integer maxResults) {
            this.putQueryParameter("maxResults", maxResults);
            this.maxResults = maxResults;
            return this;
        }

        /**
         * <p>The pagination token. Leave this parameter empty for the first request. To retrieve the next page, set this parameter to the nextToken value returned in the previous response.</p>
         * 
         * <strong>example:</strong>
         * <p>example-next-token</p>
         */
        public Builder nextToken(String nextToken) {
            this.putQueryParameter("nextToken", nextToken);
            this.nextToken = nextToken;
            return this;
        }

        @Override
        public ListSatelliteMachinesRequest build() {
            return new ListSatelliteMachinesRequest(this);
        } 

    } 

}
