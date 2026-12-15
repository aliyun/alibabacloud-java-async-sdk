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
 * {@link ListResourceRecordRequest} extends {@link RequestModel}
 *
 * <p>ListResourceRecordRequest</p>
 */
public class ListResourceRecordRequest extends Request {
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
    @com.aliyun.core.annotation.NameInMap("offset")
    private Integer offset;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("search")
    private String search;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("size")
    @com.aliyun.core.annotation.Validation(maximum = 200, minimum = 1)
    private Integer size;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("sjson")
    private String sjson;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("tag")
    private String tag;

    private ListResourceRecordRequest(Builder builder) {
        super(builder);
        this.resourceName = builder.resourceName;
        this.ids = builder.ids;
        this.includeSystemRecords = builder.includeSystemRecords;
        this.jsonFilterAcc = builder.jsonFilterAcc;
        this.jsonPath = builder.jsonPath;
        this.jsonPathValue = builder.jsonPathValue;
        this.offset = builder.offset;
        this.search = builder.search;
        this.size = builder.size;
        this.sjson = builder.sjson;
        this.tag = builder.tag;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ListResourceRecordRequest create() {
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
     * @return offset
     */
    public Integer getOffset() {
        return this.offset;
    }

    /**
     * @return search
     */
    public String getSearch() {
        return this.search;
    }

    /**
     * @return size
     */
    public Integer getSize() {
        return this.size;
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

    public static final class Builder extends Request.Builder<ListResourceRecordRequest, Builder> {
        private String resourceName; 
        private String ids; 
        private Boolean includeSystemRecords; 
        private Boolean jsonFilterAcc; 
        private String jsonPath; 
        private String jsonPathValue; 
        private Integer offset; 
        private String search; 
        private Integer size; 
        private String sjson; 
        private String tag; 

        private Builder() {
            super();
        } 

        private Builder(ListResourceRecordRequest request) {
            super(request);
            this.resourceName = request.resourceName;
            this.ids = request.ids;
            this.includeSystemRecords = request.includeSystemRecords;
            this.jsonFilterAcc = request.jsonFilterAcc;
            this.jsonPath = request.jsonPath;
            this.jsonPathValue = request.jsonPathValue;
            this.offset = request.offset;
            this.search = request.search;
            this.size = request.size;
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
         * <p>Filters records by ID. Separate multiple IDs with commas (,). A maximum of 200 IDs are supported.</p>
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
         * <p>The JSON field path. Use this parameter together with jsonPathValue.</p>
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
         * <p>The filter value of the JSON field. Use this parameter together with jsonPath.</p>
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
         * <p>The start position of the query.</p>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        public Builder offset(Integer offset) {
            this.putQueryParameter("offset", offset);
            this.offset = offset;
            return this;
        }

        /**
         * <p>Searches for the specified string in record content.</p>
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
         * <p>The maximum number of records to return. Valid values: 1 to 200.</p>
         * 
         * <strong>example:</strong>
         * <p>100</p>
         */
        public Builder size(Integer size) {
            this.putQueryParameter("size", size);
            this.size = size;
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
         * <p>Filters records by label.</p>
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
        public ListResourceRecordRequest build() {
            return new ListResourceRecordRequest(this);
        } 

    } 

}
