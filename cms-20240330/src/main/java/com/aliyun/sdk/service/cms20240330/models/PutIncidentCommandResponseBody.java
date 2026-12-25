// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.cms20240330.models;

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
 * {@link PutIncidentCommandResponseBody} extends {@link TeaModel}
 *
 * <p>PutIncidentCommandResponseBody</p>
 */
public class PutIncidentCommandResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("data")
    private Object data;

    @com.aliyun.core.annotation.NameInMap("dataList")
    private java.util.List<?> dataList;

    @com.aliyun.core.annotation.NameInMap("maxResults")
    private Long maxResults;

    @com.aliyun.core.annotation.NameInMap("nextToken")
    private String nextToken;

    @com.aliyun.core.annotation.NameInMap("requestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("totalLong")
    private Long totalLong;

    private PutIncidentCommandResponseBody(Builder builder) {
        this.data = builder.data;
        this.dataList = builder.dataList;
        this.maxResults = builder.maxResults;
        this.nextToken = builder.nextToken;
        this.requestId = builder.requestId;
        this.totalLong = builder.totalLong;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static PutIncidentCommandResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return data
     */
    public Object getData() {
        return this.data;
    }

    /**
     * @return dataList
     */
    public java.util.List<?> getDataList() {
        return this.dataList;
    }

    /**
     * @return maxResults
     */
    public Long getMaxResults() {
        return this.maxResults;
    }

    /**
     * @return nextToken
     */
    public String getNextToken() {
        return this.nextToken;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    /**
     * @return totalLong
     */
    public Long getTotalLong() {
        return this.totalLong;
    }

    public static final class Builder {
        private Object data; 
        private java.util.List<?> dataList; 
        private Long maxResults; 
        private String nextToken; 
        private String requestId; 
        private Long totalLong; 

        private Builder() {
        } 

        private Builder(PutIncidentCommandResponseBody model) {
            this.data = model.data;
            this.dataList = model.dataList;
            this.maxResults = model.maxResults;
            this.nextToken = model.nextToken;
            this.requestId = model.requestId;
            this.totalLong = model.totalLong;
        } 

        /**
         * <p>The business return value of the command. The specific content varies depending on the command. When the <code>CLAIM</code> command is executed successfully, the value is a JSON string that contains the updated event information.</p>
         * 
         * <strong>example:</strong>
         * <p>&quot;{&quot;incidentUuid&quot;:&quot;incident-0123456789abcdefghijklmno3-1j8abcde0&quot;,&quot;state&quot;:&quot;acknowledged&quot;}&quot;</p>
         */
        public Builder data(Object data) {
            this.data = data;
            return this;
        }

        /**
         * <p>The results returned on the current page for a list query command. When the <code>LIST_INCIDENTS</code> command is executed, this field contains the event records on the current page that match the query conditions.</p>
         */
        public Builder dataList(java.util.List<?> dataList) {
            this.dataList = dataList;
            return this;
        }

        /**
         * <p>The maximum number of entries to return per page during paging in the current paged query. When the <code>LIST_INCIDENTS</code> command is executed, the default value is 20 if no positive integer is specified, and the maximum value is 100.</p>
         * 
         * <strong>example:</strong>
         * <p>20</p>
         */
        public Builder maxResults(Long maxResults) {
            this.maxResults = maxResults;
            return this;
        }

        /**
         * <p>The cursor used to continue paging in a paged query. For example, when the <code>LIST_INCIDENTS</code> command is executed, you can pass the cursor returned in the response to the <code>commandContent.nextToken</code> field of the same query to request subsequent results.</p>
         * 
         * <strong>example:</strong>
         * <p>ZXhhbXBsZS1wYWdlLWN1cnNvcg==</p>
         */
        public Builder nextToken(String nextToken) {
            this.nextToken = nextToken;
            return this;
        }

        /**
         * <p>Id of the request</p>
         * 
         * <strong>example:</strong>
         * <p>123e4567-e89b-42d3-a456-426614174000</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>The total number of records that match the conditional criteria during paging in a paged query.</p>
         * 
         * <strong>example:</strong>
         * <p>42</p>
         */
        public Builder totalLong(Long totalLong) {
            this.totalLong = totalLong;
            return this;
        }

        public PutIncidentCommandResponseBody build() {
            return new PutIncidentCommandResponseBody(this);
        } 

    } 

}
