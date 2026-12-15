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
 * {@link ListNextResourceRecordRequest} extends {@link RequestModel}
 *
 * <p>ListNextResourceRecordRequest</p>
 */
public class ListNextResourceRecordRequest extends Request {
    @com.aliyun.core.annotation.Path
    @com.aliyun.core.annotation.NameInMap("resourceName")
    @com.aliyun.core.annotation.Validation(required = true, maxLength = 128, minLength = 3)
    private String resourceName;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ids")
    private String ids;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("includeSystemRecords")
    private Boolean includeSystemRecords;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("jsonFilterAcc")
    private Boolean jsonFilterAcc;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("jsonPath")
    private String jsonPath;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("jsonPathValue")
    private String jsonPathValue;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("maxResults")
    @com.aliyun.core.annotation.Validation(maximum = 200, minimum = 1)
    private Integer maxResults;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("nextToken")
    private String nextToken;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("reverse")
    private Boolean reverse;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("search")
    private String search;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("sjson")
    private String sjson;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("tag")
    private String tag;

    private ListNextResourceRecordRequest(Builder builder) {
        super(builder);
        this.resourceName = builder.resourceName;
        this.ids = builder.ids;
        this.includeSystemRecords = builder.includeSystemRecords;
        this.jsonFilterAcc = builder.jsonFilterAcc;
        this.jsonPath = builder.jsonPath;
        this.jsonPathValue = builder.jsonPathValue;
        this.maxResults = builder.maxResults;
        this.nextToken = builder.nextToken;
        this.reverse = builder.reverse;
        this.search = builder.search;
        this.sjson = builder.sjson;
        this.tag = builder.tag;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ListNextResourceRecordRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return resourceName
     */
    public String getResourceName() {
        return this.resourceName;
    }

    /**
     * @return ids
     */
    public String getIds() {
        return this.ids;
    }

    /**
     * @return includeSystemRecords
     */
    public Boolean getIncludeSystemRecords() {
        return this.includeSystemRecords;
    }

    /**
     * @return jsonFilterAcc
     */
    public Boolean getJsonFilterAcc() {
        return this.jsonFilterAcc;
    }

    /**
     * @return jsonPath
     */
    public String getJsonPath() {
        return this.jsonPath;
    }

    /**
     * @return jsonPathValue
     */
    public String getJsonPathValue() {
        return this.jsonPathValue;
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

    /**
     * @return reverse
     */
    public Boolean getReverse() {
        return this.reverse;
    }

    /**
     * @return search
     */
    public String getSearch() {
        return this.search;
    }

    /**
     * @return sjson
     */
    public String getSjson() {
        return this.sjson;
    }

    /**
     * @return tag
     */
    public String getTag() {
        return this.tag;
    }

    public static final class Builder extends Request.Builder<ListNextResourceRecordRequest, Builder> {
        private String resourceName; 
        private String ids; 
        private Boolean includeSystemRecords; 
        private Boolean jsonFilterAcc; 
        private String jsonPath; 
        private String jsonPathValue; 
        private Integer maxResults; 
        private String nextToken; 
        private Boolean reverse; 
        private String search; 
        private String sjson; 
        private String tag; 

        private Builder() {
            super();
        } 

        private Builder(ListNextResourceRecordRequest request) {
            super(request);
            this.resourceName = request.resourceName;
            this.ids = request.ids;
            this.includeSystemRecords = request.includeSystemRecords;
            this.jsonFilterAcc = request.jsonFilterAcc;
            this.jsonPath = request.jsonPath;
            this.jsonPathValue = request.jsonPathValue;
            this.maxResults = request.maxResults;
            this.nextToken = request.nextToken;
            this.reverse = request.reverse;
            this.search = request.search;
            this.sjson = request.sjson;
            this.tag = request.tag;
        } 

        /**
         * <p>The resource name.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>sls.alert.user</p>
         */
        public Builder resourceName(String resourceName) {
            this.putPathParameter("resourceName", resourceName);
            this.resourceName = resourceName;
            return this;
        }

        /**
         * <p>Filters records by ID. Separate multiple IDs with commas. A maximum of 200 IDs are supported.</p>
         * 
         * <strong>example:</strong>
         * <p>record-001,record-002</p>
         */
        public Builder ids(String ids) {
            this.putQueryParameter("ids", ids);
            this.ids = ids;
            return this;
        }

        /**
         * <p>Specifies whether to include system built-in records.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        public Builder includeSystemRecords(Boolean includeSystemRecords) {
            this.putQueryParameter("includeSystemRecords", includeSystemRecords);
            this.includeSystemRecords = includeSystemRecords;
            return this;
        }

        /**
         * <p>Specifies whether to enable JSON filter acceleration.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        public Builder jsonFilterAcc(Boolean jsonFilterAcc) {
            this.putQueryParameter("jsonFilterAcc", jsonFilterAcc);
            this.jsonFilterAcc = jsonFilterAcc;
            return this;
        }

        /**
         * <p>The JSON field path. Used together with jsonPathValue.</p>
         * 
         * <strong>example:</strong>
         * <p>$.status</p>
         */
        public Builder jsonPath(String jsonPath) {
            this.putQueryParameter("jsonPath", jsonPath);
            this.jsonPath = jsonPath;
            return this;
        }

        /**
         * <p>The filter value for the JSON field. Used together with jsonPath.</p>
         * 
         * <strong>example:</strong>
         * <p>enabled</p>
         */
        public Builder jsonPathValue(String jsonPathValue) {
            this.putQueryParameter("jsonPathValue", jsonPathValue);
            this.jsonPathValue = jsonPathValue;
            return this;
        }

        /**
         * <p>The maximum number of records to return in this request. Valid values: 1 to 200.</p>
         * 
         * <strong>example:</strong>
         * <p>100</p>
         */
        public Builder maxResults(Integer maxResults) {
            this.putQueryParameter("maxResults", maxResults);
            this.maxResults = maxResults;
            return this;
        }

        /**
         * <p>The pagination token. Do not pass this parameter for the first request. For subsequent requests, pass the nextToken value returned in the previous response.</p>
         * 
         * <strong>example:</strong>
         * <p>t7F6JzTNNTjkq2tRBH8hR0a_NcuVYQWjbVwdFeuFhkylsUhrDl0JSofT5mrbI0oV&quot;</p>
         */
        public Builder nextToken(String nextToken) {
            this.putQueryParameter("nextToken", nextToken);
            this.nextToken = nextToken;
            return this;
        }

        /**
         * <p>Specifies whether to traverse records in reverse order.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        public Builder reverse(Boolean reverse) {
            this.putQueryParameter("reverse", reverse);
            this.reverse = reverse;
            return this;
        }

        /**
         * <p>Searches for a specified string in record content.</p>
         * 
         * <strong>example:</strong>
         * <p>example</p>
         */
        public Builder search(String search) {
            this.putQueryParameter("search", search);
            this.search = search;
            return this;
        }

        /**
         * <p>Searches by JSON content.</p>
         * 
         * <strong>example:</strong>
         * <p>status</p>
         */
        public Builder sjson(String sjson) {
            this.putQueryParameter("sjson", sjson);
            this.sjson = sjson;
            return this;
        }

        /**
         * <p>Filters records by tag.</p>
         * 
         * <strong>example:</strong>
         * <p>production</p>
         */
        public Builder tag(String tag) {
            this.putQueryParameter("tag", tag);
            this.tag = tag;
            return this;
        }

        @Override
        public ListNextResourceRecordRequest build() {
            return new ListNextResourceRecordRequest(this);
        } 

    } 

}
