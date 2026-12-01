// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.dataphin_public20230630.models;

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
 * {@link ListDatasetsResponseBody} extends {@link TeaModel}
 *
 * <p>ListDatasetsResponseBody</p>
 */
public class ListDatasetsResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("Code")
    private String code;

    @com.aliyun.core.annotation.NameInMap("HttpStatusCode")
    private Integer httpStatusCode;

    @com.aliyun.core.annotation.NameInMap("Message")
    private String message;

    @com.aliyun.core.annotation.NameInMap("PageResult")
    private PageResult pageResult;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("Success")
    private Boolean success;

    private ListDatasetsResponseBody(Builder builder) {
        this.code = builder.code;
        this.httpStatusCode = builder.httpStatusCode;
        this.message = builder.message;
        this.pageResult = builder.pageResult;
        this.requestId = builder.requestId;
        this.success = builder.success;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ListDatasetsResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return code
     */
    public String getCode() {
        return this.code;
    }

    /**
     * @return httpStatusCode
     */
    public Integer getHttpStatusCode() {
        return this.httpStatusCode;
    }

    /**
     * @return message
     */
    public String getMessage() {
        return this.message;
    }

    /**
     * @return pageResult
     */
    public PageResult getPageResult() {
        return this.pageResult;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    /**
     * @return success
     */
    public Boolean getSuccess() {
        return this.success;
    }

    public static final class Builder {
        private String code; 
        private Integer httpStatusCode; 
        private String message; 
        private PageResult pageResult; 
        private String requestId; 
        private Boolean success; 

        private Builder() {
        } 

        private Builder(ListDatasetsResponseBody model) {
            this.code = model.code;
            this.httpStatusCode = model.httpStatusCode;
            this.message = model.message;
            this.pageResult = model.pageResult;
            this.requestId = model.requestId;
            this.success = model.success;
        } 

        /**
         * <p>The backend response code.</p>
         * 
         * <strong>example:</strong>
         * <p>OK</p>
         */
        public Builder code(String code) {
            this.code = code;
            return this;
        }

        /**
         * <p>The HTTP status code.</p>
         * 
         * <strong>example:</strong>
         * <p>200</p>
         */
        public Builder httpStatusCode(Integer httpStatusCode) {
            this.httpStatusCode = httpStatusCode;
            return this;
        }

        /**
         * <p>The backend exception details.</p>
         * 
         * <strong>example:</strong>
         * <p>internal error</p>
         */
        public Builder message(String message) {
            this.message = message;
            return this;
        }

        /**
         * <p>The paginated result.</p>
         */
        public Builder pageResult(PageResult pageResult) {
            this.pageResult = pageResult;
            return this;
        }

        /**
         * <p>Id of the request</p>
         * 
         * <strong>example:</strong>
         * <p>82E78D6B-AA8F-1FEF-8AA3-5C9DA2A79140</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>Indicates whether the request is successful.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder success(Boolean success) {
            this.success = success;
            return this;
        }

        public ListDatasetsResponseBody build() {
            return new ListDatasetsResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link ListDatasetsResponseBody} extends {@link TeaModel}
     *
     * <p>ListDatasetsResponseBody</p>
     */
    public static class OwnerList extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("UserId")
        private String userId;

        @com.aliyun.core.annotation.NameInMap("UserName")
        private String userName;

        private OwnerList(Builder builder) {
            this.userId = builder.userId;
            this.userName = builder.userName;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static OwnerList create() {
            return builder().build();
        }

        /**
         * @return userId
         */
        public String getUserId() {
            return this.userId;
        }

        /**
         * @return userName
         */
        public String getUserName() {
            return this.userName;
        }

        public static final class Builder {
            private String userId; 
            private String userName; 

            private Builder() {
            } 

            private Builder(OwnerList model) {
                this.userId = model.userId;
                this.userName = model.userName;
            } 

            /**
             * <p>The user ID.</p>
             * 
             * <strong>example:</strong>
             * <p>300001391</p>
             */
            public Builder userId(String userId) {
                this.userId = userId;
                return this;
            }

            /**
             * <p>The username.</p>
             * 
             * <strong>example:</strong>
             * <p>Zhang San</p>
             */
            public Builder userName(String userName) {
                this.userName = userName;
                return this;
            }

            public OwnerList build() {
                return new OwnerList(this);
            } 

        } 

    }
    /**
     * 
     * {@link ListDatasetsResponseBody} extends {@link TeaModel}
     *
     * <p>ListDatasetsResponseBody</p>
     */
    public static class RequestParamList extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("DateFormat")
        private String dateFormat;

        @com.aliyun.core.annotation.NameInMap("DefaultValue")
        private String defaultValue;

        @com.aliyun.core.annotation.NameInMap("Descr")
        private String descr;

        @com.aliyun.core.annotation.NameInMap("IsUrl")
        private Boolean isUrl;

        @com.aliyun.core.annotation.NameInMap("MappingColumn")
        private String mappingColumn;

        @com.aliyun.core.annotation.NameInMap("Must")
        private Boolean must;

        @com.aliyun.core.annotation.NameInMap("Operator")
        private String operator;

        @com.aliyun.core.annotation.NameInMap("Optional")
        private Boolean optional;

        @com.aliyun.core.annotation.NameInMap("OriginalColumn")
        private String originalColumn;

        @com.aliyun.core.annotation.NameInMap("ParamName")
        private String paramName;

        @com.aliyun.core.annotation.NameInMap("ParamType")
        private String paramType;

        @com.aliyun.core.annotation.NameInMap("Sample")
        private String sample;

        @com.aliyun.core.annotation.NameInMap("SeqNum")
        private Integer seqNum;

        private RequestParamList(Builder builder) {
            this.dateFormat = builder.dateFormat;
            this.defaultValue = builder.defaultValue;
            this.descr = builder.descr;
            this.isUrl = builder.isUrl;
            this.mappingColumn = builder.mappingColumn;
            this.must = builder.must;
            this.operator = builder.operator;
            this.optional = builder.optional;
            this.originalColumn = builder.originalColumn;
            this.paramName = builder.paramName;
            this.paramType = builder.paramType;
            this.sample = builder.sample;
            this.seqNum = builder.seqNum;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static RequestParamList create() {
            return builder().build();
        }

        /**
         * @return dateFormat
         */
        public String getDateFormat() {
            return this.dateFormat;
        }

        /**
         * @return defaultValue
         */
        public String getDefaultValue() {
            return this.defaultValue;
        }

        /**
         * @return descr
         */
        public String getDescr() {
            return this.descr;
        }

        /**
         * @return isUrl
         */
        public Boolean getIsUrl() {
            return this.isUrl;
        }

        /**
         * @return mappingColumn
         */
        public String getMappingColumn() {
            return this.mappingColumn;
        }

        /**
         * @return must
         */
        public Boolean getMust() {
            return this.must;
        }

        /**
         * @return operator
         */
        public String getOperator() {
            return this.operator;
        }

        /**
         * @return optional
         */
        public Boolean getOptional() {
            return this.optional;
        }

        /**
         * @return originalColumn
         */
        public String getOriginalColumn() {
            return this.originalColumn;
        }

        /**
         * @return paramName
         */
        public String getParamName() {
            return this.paramName;
        }

        /**
         * @return paramType
         */
        public String getParamType() {
            return this.paramType;
        }

        /**
         * @return sample
         */
        public String getSample() {
            return this.sample;
        }

        /**
         * @return seqNum
         */
        public Integer getSeqNum() {
            return this.seqNum;
        }

        public static final class Builder {
            private String dateFormat; 
            private String defaultValue; 
            private String descr; 
            private Boolean isUrl; 
            private String mappingColumn; 
            private Boolean must; 
            private String operator; 
            private Boolean optional; 
            private String originalColumn; 
            private String paramName; 
            private String paramType; 
            private String sample; 
            private Integer seqNum; 

            private Builder() {
            } 

            private Builder(RequestParamList model) {
                this.dateFormat = model.dateFormat;
                this.defaultValue = model.defaultValue;
                this.descr = model.descr;
                this.isUrl = model.isUrl;
                this.mappingColumn = model.mappingColumn;
                this.must = model.must;
                this.operator = model.operator;
                this.optional = model.optional;
                this.originalColumn = model.originalColumn;
                this.paramName = model.paramName;
                this.paramType = model.paramType;
                this.sample = model.sample;
                this.seqNum = model.seqNum;
            } 

            /**
             * <p>The date format.</p>
             * 
             * <strong>example:</strong>
             * <p>yyyyMMdd</p>
             */
            public Builder dateFormat(String dateFormat) {
                this.dateFormat = dateFormat;
                return this;
            }

            /**
             * <p>The default value.</p>
             * 
             * <strong>example:</strong>
             * <p>test</p>
             */
            public Builder defaultValue(String defaultValue) {
                this.defaultValue = defaultValue;
                return this;
            }

            /**
             * <p>The description.</p>
             * 
             * <strong>example:</strong>
             * <p>test</p>
             */
            public Builder descr(String descr) {
                this.descr = descr;
                return this;
            }

            /**
             * <p>Specifies whether the parameter is a URL parameter.</p>
             */
            public Builder isUrl(Boolean isUrl) {
                this.isUrl = isUrl;
                return this;
            }

            /**
             * <p>The mapping column.</p>
             * 
             * <strong>example:</strong>
             * <p>col02</p>
             */
            public Builder mappingColumn(String mappingColumn) {
                this.mappingColumn = mappingColumn;
                return this;
            }

            /**
             * <p>Specifies whether the parameter is required.</p>
             */
            public Builder must(Boolean must) {
                this.must = must;
                return this;
            }

            /**
             * <p>The operator.</p>
             * 
             * <strong>example:</strong>
             * <p>=</p>
             */
            public Builder operator(String operator) {
                this.operator = operator;
                return this;
            }

            /**
             * <p>Specifies whether the parameter is optional.</p>
             */
            public Builder optional(Boolean optional) {
                this.optional = optional;
                return this;
            }

            /**
             * <p>The original column name.</p>
             * 
             * <strong>example:</strong>
             * <p>colx</p>
             */
            public Builder originalColumn(String originalColumn) {
                this.originalColumn = originalColumn;
                return this;
            }

            /**
             * <p>The parameter name.</p>
             * 
             * <strong>example:</strong>
             * <p>p1</p>
             */
            public Builder paramName(String paramName) {
                this.paramName = paramName;
                return this;
            }

            /**
             * <p>The parameter type.</p>
             * 
             * <strong>example:</strong>
             * <p>int</p>
             */
            public Builder paramType(String paramType) {
                this.paramType = paramType;
                return this;
            }

            /**
             * <p>The sample value.</p>
             * 
             * <strong>example:</strong>
             * <p>test</p>
             */
            public Builder sample(String sample) {
                this.sample = sample;
                return this;
            }

            /**
             * <p>The sequence number.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder seqNum(Integer seqNum) {
                this.seqNum = seqNum;
                return this;
            }

            public RequestParamList build() {
                return new RequestParamList(this);
            } 

        } 

    }
    /**
     * 
     * {@link ListDatasetsResponseBody} extends {@link TeaModel}
     *
     * <p>ListDatasetsResponseBody</p>
     */
    public static class ResponseParamList extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("DateFormat")
        private String dateFormat;

        @com.aliyun.core.annotation.NameInMap("Descr")
        private String descr;

        @com.aliyun.core.annotation.NameInMap("IsUrl")
        private Boolean isUrl;

        @com.aliyun.core.annotation.NameInMap("MappingColumn")
        private String mappingColumn;

        @com.aliyun.core.annotation.NameInMap("OriginalColumn")
        private String originalColumn;

        @com.aliyun.core.annotation.NameInMap("ParamName")
        private String paramName;

        @com.aliyun.core.annotation.NameInMap("ParamType")
        private String paramType;

        @com.aliyun.core.annotation.NameInMap("Sample")
        private String sample;

        @com.aliyun.core.annotation.NameInMap("SeqNum")
        private String seqNum;

        private ResponseParamList(Builder builder) {
            this.dateFormat = builder.dateFormat;
            this.descr = builder.descr;
            this.isUrl = builder.isUrl;
            this.mappingColumn = builder.mappingColumn;
            this.originalColumn = builder.originalColumn;
            this.paramName = builder.paramName;
            this.paramType = builder.paramType;
            this.sample = builder.sample;
            this.seqNum = builder.seqNum;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static ResponseParamList create() {
            return builder().build();
        }

        /**
         * @return dateFormat
         */
        public String getDateFormat() {
            return this.dateFormat;
        }

        /**
         * @return descr
         */
        public String getDescr() {
            return this.descr;
        }

        /**
         * @return isUrl
         */
        public Boolean getIsUrl() {
            return this.isUrl;
        }

        /**
         * @return mappingColumn
         */
        public String getMappingColumn() {
            return this.mappingColumn;
        }

        /**
         * @return originalColumn
         */
        public String getOriginalColumn() {
            return this.originalColumn;
        }

        /**
         * @return paramName
         */
        public String getParamName() {
            return this.paramName;
        }

        /**
         * @return paramType
         */
        public String getParamType() {
            return this.paramType;
        }

        /**
         * @return sample
         */
        public String getSample() {
            return this.sample;
        }

        /**
         * @return seqNum
         */
        public String getSeqNum() {
            return this.seqNum;
        }

        public static final class Builder {
            private String dateFormat; 
            private String descr; 
            private Boolean isUrl; 
            private String mappingColumn; 
            private String originalColumn; 
            private String paramName; 
            private String paramType; 
            private String sample; 
            private String seqNum; 

            private Builder() {
            } 

            private Builder(ResponseParamList model) {
                this.dateFormat = model.dateFormat;
                this.descr = model.descr;
                this.isUrl = model.isUrl;
                this.mappingColumn = model.mappingColumn;
                this.originalColumn = model.originalColumn;
                this.paramName = model.paramName;
                this.paramType = model.paramType;
                this.sample = model.sample;
                this.seqNum = model.seqNum;
            } 

            /**
             * <p>The date format.</p>
             * 
             * <strong>example:</strong>
             * <p>yyyyMMdd</p>
             */
            public Builder dateFormat(String dateFormat) {
                this.dateFormat = dateFormat;
                return this;
            }

            /**
             * <p>The description.</p>
             * 
             * <strong>example:</strong>
             * <p>test</p>
             */
            public Builder descr(String descr) {
                this.descr = descr;
                return this;
            }

            /**
             * <p>Specifies whether the parameter is a URL parameter.</p>
             */
            public Builder isUrl(Boolean isUrl) {
                this.isUrl = isUrl;
                return this;
            }

            /**
             * <p>The mapping column.</p>
             * 
             * <strong>example:</strong>
             * <p>col1</p>
             */
            public Builder mappingColumn(String mappingColumn) {
                this.mappingColumn = mappingColumn;
                return this;
            }

            /**
             * <p>The original column name.</p>
             * 
             * <strong>example:</strong>
             * <p>colx</p>
             */
            public Builder originalColumn(String originalColumn) {
                this.originalColumn = originalColumn;
                return this;
            }

            /**
             * <p>The parameter name.</p>
             * 
             * <strong>example:</strong>
             * <p>p2</p>
             */
            public Builder paramName(String paramName) {
                this.paramName = paramName;
                return this;
            }

            /**
             * <p>The parameter type.</p>
             * 
             * <strong>example:</strong>
             * <p>int</p>
             */
            public Builder paramType(String paramType) {
                this.paramType = paramType;
                return this;
            }

            /**
             * <p>The sample value.</p>
             * 
             * <strong>example:</strong>
             * <p>test</p>
             */
            public Builder sample(String sample) {
                this.sample = sample;
                return this;
            }

            /**
             * <p>The sequence number.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder seqNum(String seqNum) {
                this.seqNum = seqNum;
                return this;
            }

            public ResponseParamList build() {
                return new ResponseParamList(this);
            } 

        } 

    }
    /**
     * 
     * {@link ListDatasetsResponseBody} extends {@link TeaModel}
     *
     * <p>ListDatasetsResponseBody</p>
     */
    public static class ApiInfo extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("ApiNo")
        private Long apiNo;

        @com.aliyun.core.annotation.NameInMap("ExecTimeout")
        @com.aliyun.core.annotation.Validation(required = true)
        private Integer execTimeout;

        @com.aliyun.core.annotation.NameInMap("ExecuteMode")
        @com.aliyun.core.annotation.Validation(required = true)
        private Integer executeMode;

        @com.aliyun.core.annotation.NameInMap("OsApiGroup")
        @com.aliyun.core.annotation.Validation(required = true)
        private Integer osApiGroup;

        @com.aliyun.core.annotation.NameInMap("OsApiGroupName")
        private String osApiGroupName;

        @com.aliyun.core.annotation.NameInMap("OsProject")
        @com.aliyun.core.annotation.Validation(required = true)
        private Integer osProject;

        @com.aliyun.core.annotation.NameInMap("OsProjectName")
        private String osProjectName;

        @com.aliyun.core.annotation.NameInMap("Protocol")
        @com.aliyun.core.annotation.Validation(required = true)
        private Integer protocol;

        @com.aliyun.core.annotation.NameInMap("RequestMethod")
        @com.aliyun.core.annotation.Validation(required = true)
        private Integer requestMethod;

        @com.aliyun.core.annotation.NameInMap("RequestParamList")
        @com.aliyun.core.annotation.Validation(required = true)
        private java.util.List<RequestParamList> requestParamList;

        @com.aliyun.core.annotation.NameInMap("ResponseParamList")
        private java.util.List<ResponseParamList> responseParamList;

        @com.aliyun.core.annotation.NameInMap("Timeout")
        @com.aliyun.core.annotation.Validation(required = true)
        private Integer timeout;

        private ApiInfo(Builder builder) {
            this.apiNo = builder.apiNo;
            this.execTimeout = builder.execTimeout;
            this.executeMode = builder.executeMode;
            this.osApiGroup = builder.osApiGroup;
            this.osApiGroupName = builder.osApiGroupName;
            this.osProject = builder.osProject;
            this.osProjectName = builder.osProjectName;
            this.protocol = builder.protocol;
            this.requestMethod = builder.requestMethod;
            this.requestParamList = builder.requestParamList;
            this.responseParamList = builder.responseParamList;
            this.timeout = builder.timeout;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static ApiInfo create() {
            return builder().build();
        }

        /**
         * @return apiNo
         */
        public Long getApiNo() {
            return this.apiNo;
        }

        /**
         * @return execTimeout
         */
        public Integer getExecTimeout() {
            return this.execTimeout;
        }

        /**
         * @return executeMode
         */
        public Integer getExecuteMode() {
            return this.executeMode;
        }

        /**
         * @return osApiGroup
         */
        public Integer getOsApiGroup() {
            return this.osApiGroup;
        }

        /**
         * @return osApiGroupName
         */
        public String getOsApiGroupName() {
            return this.osApiGroupName;
        }

        /**
         * @return osProject
         */
        public Integer getOsProject() {
            return this.osProject;
        }

        /**
         * @return osProjectName
         */
        public String getOsProjectName() {
            return this.osProjectName;
        }

        /**
         * @return protocol
         */
        public Integer getProtocol() {
            return this.protocol;
        }

        /**
         * @return requestMethod
         */
        public Integer getRequestMethod() {
            return this.requestMethod;
        }

        /**
         * @return requestParamList
         */
        public java.util.List<RequestParamList> getRequestParamList() {
            return this.requestParamList;
        }

        /**
         * @return responseParamList
         */
        public java.util.List<ResponseParamList> getResponseParamList() {
            return this.responseParamList;
        }

        /**
         * @return timeout
         */
        public Integer getTimeout() {
            return this.timeout;
        }

        public static final class Builder {
            private Long apiNo; 
            private Integer execTimeout; 
            private Integer executeMode; 
            private Integer osApiGroup; 
            private String osApiGroupName; 
            private Integer osProject; 
            private String osProjectName; 
            private Integer protocol; 
            private Integer requestMethod; 
            private java.util.List<RequestParamList> requestParamList; 
            private java.util.List<ResponseParamList> responseParamList; 
            private Integer timeout; 

            private Builder() {
            } 

            private Builder(ApiInfo model) {
                this.apiNo = model.apiNo;
                this.execTimeout = model.execTimeout;
                this.executeMode = model.executeMode;
                this.osApiGroup = model.osApiGroup;
                this.osApiGroupName = model.osApiGroupName;
                this.osProject = model.osProject;
                this.osProjectName = model.osProjectName;
                this.protocol = model.protocol;
                this.requestMethod = model.requestMethod;
                this.requestParamList = model.requestParamList;
                this.responseParamList = model.responseParamList;
                this.timeout = model.timeout;
            } 

            /**
             * <p>The business ID.</p>
             * 
             * <strong>example:</strong>
             * <p>1012</p>
             */
            public Builder apiNo(Long apiNo) {
                this.apiNo = apiNo;
                return this;
            }

            /**
             * <p>The execution timeout period in seconds.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>60</p>
             */
            public Builder execTimeout(Integer execTimeout) {
                this.execTimeout = execTimeout;
                return this;
            }

            /**
             * <p>The execution mode. Valid values: 1: Synchronous. 2: Asynchronous.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder executeMode(Integer executeMode) {
                this.executeMode = executeMode;
                return this;
            }

            /**
             * <p>The data service API group.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>1011</p>
             */
            public Builder osApiGroup(Integer osApiGroup) {
                this.osApiGroup = osApiGroup;
                return this;
            }

            /**
             * <p>The name of the data service API group.</p>
             * 
             * <strong>example:</strong>
             * <p>test</p>
             */
            public Builder osApiGroupName(String osApiGroupName) {
                this.osApiGroupName = osApiGroupName;
                return this;
            }

            /**
             * <p>The data service project.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>1012</p>
             */
            public Builder osProject(Integer osProject) {
                this.osProject = osProject;
                return this;
            }

            /**
             * <p>The name of the data service project.</p>
             * 
             * <strong>example:</strong>
             * <p>test</p>
             */
            public Builder osProjectName(String osProjectName) {
                this.osProjectName = osProjectName;
                return this;
            }

            /**
             * <p>The protocol type. Valid values: 1: HTTPS. 2: HTTP. 3: HTTP and HTTPS.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder protocol(Integer protocol) {
                this.protocol = protocol;
                return this;
            }

            /**
             * <p>The request method. Valid values: 1: GET. 2: LIST.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder requestMethod(Integer requestMethod) {
                this.requestMethod = requestMethod;
                return this;
            }

            /**
             * <p>The request parameter list.</p>
             * <p>This parameter is required.</p>
             */
            public Builder requestParamList(java.util.List<RequestParamList> requestParamList) {
                this.requestParamList = requestParamList;
                return this;
            }

            /**
             * <p>The response parameter list.</p>
             */
            public Builder responseParamList(java.util.List<ResponseParamList> responseParamList) {
                this.responseParamList = responseParamList;
                return this;
            }

            /**
             * <p>The timeout period in seconds.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>60</p>
             */
            public Builder timeout(Integer timeout) {
                this.timeout = timeout;
                return this;
            }

            public ApiInfo build() {
                return new ApiInfo(this);
            } 

        } 

    }
    /**
     * 
     * {@link ListDatasetsResponseBody} extends {@link TeaModel}
     *
     * <p>ListDatasetsResponseBody</p>
     */
    public static class FileStorageConfig extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("DataSourceId")
        @com.aliyun.core.annotation.Validation(required = true)
        private String dataSourceId;

        @com.aliyun.core.annotation.NameInMap("DataSourceName")
        private String dataSourceName;

        @com.aliyun.core.annotation.NameInMap("DevPath")
        private String devPath;

        @com.aliyun.core.annotation.NameInMap("MountPath")
        @com.aliyun.core.annotation.Validation(required = true)
        private String mountPath;

        @com.aliyun.core.annotation.NameInMap("ProdPath")
        @com.aliyun.core.annotation.Validation(required = true)
        private String prodPath;

        private FileStorageConfig(Builder builder) {
            this.dataSourceId = builder.dataSourceId;
            this.dataSourceName = builder.dataSourceName;
            this.devPath = builder.devPath;
            this.mountPath = builder.mountPath;
            this.prodPath = builder.prodPath;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static FileStorageConfig create() {
            return builder().build();
        }

        /**
         * @return dataSourceId
         */
        public String getDataSourceId() {
            return this.dataSourceId;
        }

        /**
         * @return dataSourceName
         */
        public String getDataSourceName() {
            return this.dataSourceName;
        }

        /**
         * @return devPath
         */
        public String getDevPath() {
            return this.devPath;
        }

        /**
         * @return mountPath
         */
        public String getMountPath() {
            return this.mountPath;
        }

        /**
         * @return prodPath
         */
        public String getProdPath() {
            return this.prodPath;
        }

        public static final class Builder {
            private String dataSourceId; 
            private String dataSourceName; 
            private String devPath; 
            private String mountPath; 
            private String prodPath; 

            private Builder() {
            } 

            private Builder(FileStorageConfig model) {
                this.dataSourceId = model.dataSourceId;
                this.dataSourceName = model.dataSourceName;
                this.devPath = model.devPath;
                this.mountPath = model.mountPath;
                this.prodPath = model.prodPath;
            } 

            /**
             * <p>The data source ID.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>7445343860022804608</p>
             */
            public Builder dataSourceId(String dataSourceId) {
                this.dataSourceId = dataSourceId;
                return this;
            }

            /**
             * <p>The data source name.</p>
             * 
             * <strong>example:</strong>
             * <p>Test data source</p>
             */
            public Builder dataSourceName(String dataSourceName) {
                this.dataSourceName = dataSourceName;
                return this;
            }

            /**
             * <p>The development path (not required for basic projects).</p>
             * 
             * <strong>example:</strong>
             * <p>HTML content extraction/test423/</p>
             */
            public Builder devPath(String devPath) {
                this.devPath = devPath;
                return this;
            }

            /**
             * <p>The mount path.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>/var/run/openresty/cache/corp</p>
             */
            public Builder mountPath(String mountPath) {
                this.mountPath = mountPath;
                return this;
            }

            /**
             * <p>The production path.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>HTML content extraction/test423/</p>
             */
            public Builder prodPath(String prodPath) {
                this.prodPath = prodPath;
                return this;
            }

            public FileStorageConfig build() {
                return new FileStorageConfig(this);
            } 

        } 

    }
    /**
     * 
     * {@link ListDatasetsResponseBody} extends {@link TeaModel}
     *
     * <p>ListDatasetsResponseBody</p>
     */
    public static class VectorIndexConfig extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Dimension")
        @com.aliyun.core.annotation.Validation(required = true)
        private Long dimension;

        @com.aliyun.core.annotation.NameInMap("EmbeddingModel")
        @com.aliyun.core.annotation.Validation(required = true)
        private String embeddingModel;

        @com.aliyun.core.annotation.NameInMap("IndexParams")
        private java.util.Map<String, ?> indexParams;

        @com.aliyun.core.annotation.NameInMap("IndexType")
        @com.aliyun.core.annotation.Validation(required = true)
        private String indexType;

        @com.aliyun.core.annotation.NameInMap("SimilarityType")
        @com.aliyun.core.annotation.Validation(required = true)
        private String similarityType;

        private VectorIndexConfig(Builder builder) {
            this.dimension = builder.dimension;
            this.embeddingModel = builder.embeddingModel;
            this.indexParams = builder.indexParams;
            this.indexType = builder.indexType;
            this.similarityType = builder.similarityType;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static VectorIndexConfig create() {
            return builder().build();
        }

        /**
         * @return dimension
         */
        public Long getDimension() {
            return this.dimension;
        }

        /**
         * @return embeddingModel
         */
        public String getEmbeddingModel() {
            return this.embeddingModel;
        }

        /**
         * @return indexParams
         */
        public java.util.Map<String, ?> getIndexParams() {
            return this.indexParams;
        }

        /**
         * @return indexType
         */
        public String getIndexType() {
            return this.indexType;
        }

        /**
         * @return similarityType
         */
        public String getSimilarityType() {
            return this.similarityType;
        }

        public static final class Builder {
            private Long dimension; 
            private String embeddingModel; 
            private java.util.Map<String, ?> indexParams; 
            private String indexType; 
            private String similarityType; 

            private Builder() {
            } 

            private Builder(VectorIndexConfig model) {
                this.dimension = model.dimension;
                this.embeddingModel = model.embeddingModel;
                this.indexParams = model.indexParams;
                this.indexType = model.indexType;
                this.similarityType = model.similarityType;
            } 

            /**
             * <p>The vector dimension.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>0</p>
             */
            public Builder dimension(Long dimension) {
                this.dimension = dimension;
                return this;
            }

            /**
             * <p>The embedding model.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>MultiModal-Embedding</p>
             */
            public Builder embeddingModel(String embeddingModel) {
                this.embeddingModel = embeddingModel;
                return this;
            }

            /**
             * <p>The index build parameters.</p>
             * 
             * <strong>example:</strong>
             * <p>{&quot;test&quot;:&quot;test&quot;,&quot;test2&quot;:1}</p>
             */
            public Builder indexParams(java.util.Map<String, ?> indexParams) {
                this.indexParams = indexParams;
                return this;
            }

            /**
             * <p>The index type. PostgreSQL supports IVFFlat and HNSW. Milvus supports all index types.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>AUTOINDEX</p>
             */
            public Builder indexType(String indexType) {
                this.indexType = indexType;
                return this;
            }

            /**
             * <p>The similarity type. Valid values: COSINE, L2, and IP. Default value: COSINE.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>COSINE</p>
             */
            public Builder similarityType(String similarityType) {
                this.similarityType = similarityType;
                return this;
            }

            public VectorIndexConfig build() {
                return new VectorIndexConfig(this);
            } 

        } 

    }
    /**
     * 
     * {@link ListDatasetsResponseBody} extends {@link TeaModel}
     *
     * <p>ListDatasetsResponseBody</p>
     */
    public static class Columns extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Comment")
        private String comment;

        @com.aliyun.core.annotation.NameInMap("ElementType")
        private String elementType;

        @com.aliyun.core.annotation.NameInMap("MaxCapacity")
        private Integer maxCapacity;

        @com.aliyun.core.annotation.NameInMap("Name")
        @com.aliyun.core.annotation.Validation(required = true)
        private String name;

        @com.aliyun.core.annotation.NameInMap("Pk")
        @com.aliyun.core.annotation.Validation(required = true)
        private Boolean pk;

        @com.aliyun.core.annotation.NameInMap("Type")
        @com.aliyun.core.annotation.Validation(required = true)
        private String type;

        @com.aliyun.core.annotation.NameInMap("Url")
        private Boolean url;

        @com.aliyun.core.annotation.NameInMap("VectorIndexConfig")
        private VectorIndexConfig vectorIndexConfig;

        private Columns(Builder builder) {
            this.comment = builder.comment;
            this.elementType = builder.elementType;
            this.maxCapacity = builder.maxCapacity;
            this.name = builder.name;
            this.pk = builder.pk;
            this.type = builder.type;
            this.url = builder.url;
            this.vectorIndexConfig = builder.vectorIndexConfig;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Columns create() {
            return builder().build();
        }

        /**
         * @return comment
         */
        public String getComment() {
            return this.comment;
        }

        /**
         * @return elementType
         */
        public String getElementType() {
            return this.elementType;
        }

        /**
         * @return maxCapacity
         */
        public Integer getMaxCapacity() {
            return this.maxCapacity;
        }

        /**
         * @return name
         */
        public String getName() {
            return this.name;
        }

        /**
         * @return pk
         */
        public Boolean getPk() {
            return this.pk;
        }

        /**
         * @return type
         */
        public String getType() {
            return this.type;
        }

        /**
         * @return url
         */
        public Boolean getUrl() {
            return this.url;
        }

        /**
         * @return vectorIndexConfig
         */
        public VectorIndexConfig getVectorIndexConfig() {
            return this.vectorIndexConfig;
        }

        public static final class Builder {
            private String comment; 
            private String elementType; 
            private Integer maxCapacity; 
            private String name; 
            private Boolean pk; 
            private String type; 
            private Boolean url; 
            private VectorIndexConfig vectorIndexConfig; 

            private Builder() {
            } 

            private Builder(Columns model) {
                this.comment = model.comment;
                this.elementType = model.elementType;
                this.maxCapacity = model.maxCapacity;
                this.name = model.name;
                this.pk = model.pk;
                this.type = model.type;
                this.url = model.url;
                this.vectorIndexConfig = model.vectorIndexConfig;
            } 

            /**
             * <p>The column description.</p>
             * 
             * <strong>example:</strong>
             * <p>Primary key</p>
             */
            public Builder comment(String comment) {
                this.comment = comment;
                return this;
            }

            /**
             * <p>The subtype of the array element. This parameter is valid only when the type is ARRAY.</p>
             * 
             * <strong>example:</strong>
             * <p>INT64</p>
             */
            public Builder elementType(String elementType) {
                this.elementType = elementType;
                return this;
            }

            /**
             * <p>The maximum capacity of the array. This parameter is valid only when the type is ARRAY. Default value: 4096.</p>
             * 
             * <strong>example:</strong>
             * <p>20</p>
             */
            public Builder maxCapacity(Integer maxCapacity) {
                this.maxCapacity = maxCapacity;
                return this;
            }

            /**
             * <p>The column name.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>id</p>
             */
            public Builder name(String name) {
                this.name = name;
                return this;
            }

            /**
             * <p>Specifies whether the column is a primary key.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder pk(Boolean pk) {
                this.pk = pk;
                return this;
            }

            /**
             * <p>The column type.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>int8</p>
             */
            public Builder type(String type) {
                this.type = type;
                return this;
            }

            /**
             * <p>Specifies whether the column is a URL.</p>
             * 
             * <strong>example:</strong>
             * <p>false</p>
             */
            public Builder url(Boolean url) {
                this.url = url;
                return this;
            }

            /**
             * <p>The vector index configuration.</p>
             */
            public Builder vectorIndexConfig(VectorIndexConfig vectorIndexConfig) {
                this.vectorIndexConfig = vectorIndexConfig;
                return this;
            }

            public Columns build() {
                return new Columns(this);
            } 

        } 

    }
    /**
     * 
     * {@link ListDatasetsResponseBody} extends {@link TeaModel}
     *
     * <p>ListDatasetsResponseBody</p>
     */
    public static class TableSchema extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Columns")
        private java.util.List<Columns> columns;

        private TableSchema(Builder builder) {
            this.columns = builder.columns;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static TableSchema create() {
            return builder().build();
        }

        /**
         * @return columns
         */
        public java.util.List<Columns> getColumns() {
            return this.columns;
        }

        public static final class Builder {
            private java.util.List<Columns> columns; 

            private Builder() {
            } 

            private Builder(TableSchema model) {
                this.columns = model.columns;
            } 

            /**
             * <p>The list of columns.</p>
             */
            public Builder columns(java.util.List<Columns> columns) {
                this.columns = columns;
                return this;
            }

            public TableSchema build() {
                return new TableSchema(this);
            } 

        } 

    }
    /**
     * 
     * {@link ListDatasetsResponseBody} extends {@link TeaModel}
     *
     * <p>ListDatasetsResponseBody</p>
     */
    public static class MetadataStorageConfig extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("DataSourceId")
        @com.aliyun.core.annotation.Validation(required = true)
        private String dataSourceId;

        @com.aliyun.core.annotation.NameInMap("DataSourceName")
        private String dataSourceName;

        @com.aliyun.core.annotation.NameInMap("DevSchema")
        private String devSchema;

        @com.aliyun.core.annotation.NameInMap("MetadataStorageMode")
        @com.aliyun.core.annotation.Validation(required = true)
        private String metadataStorageMode;

        @com.aliyun.core.annotation.NameInMap("MetadataStorageType")
        private String metadataStorageType;

        @com.aliyun.core.annotation.NameInMap("ProdSchema")
        @com.aliyun.core.annotation.Validation(required = true)
        private String prodSchema;

        @com.aliyun.core.annotation.NameInMap("TableName")
        @com.aliyun.core.annotation.Validation(required = true)
        private String tableName;

        @com.aliyun.core.annotation.NameInMap("TableSchema")
        private TableSchema tableSchema;

        private MetadataStorageConfig(Builder builder) {
            this.dataSourceId = builder.dataSourceId;
            this.dataSourceName = builder.dataSourceName;
            this.devSchema = builder.devSchema;
            this.metadataStorageMode = builder.metadataStorageMode;
            this.metadataStorageType = builder.metadataStorageType;
            this.prodSchema = builder.prodSchema;
            this.tableName = builder.tableName;
            this.tableSchema = builder.tableSchema;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static MetadataStorageConfig create() {
            return builder().build();
        }

        /**
         * @return dataSourceId
         */
        public String getDataSourceId() {
            return this.dataSourceId;
        }

        /**
         * @return dataSourceName
         */
        public String getDataSourceName() {
            return this.dataSourceName;
        }

        /**
         * @return devSchema
         */
        public String getDevSchema() {
            return this.devSchema;
        }

        /**
         * @return metadataStorageMode
         */
        public String getMetadataStorageMode() {
            return this.metadataStorageMode;
        }

        /**
         * @return metadataStorageType
         */
        public String getMetadataStorageType() {
            return this.metadataStorageType;
        }

        /**
         * @return prodSchema
         */
        public String getProdSchema() {
            return this.prodSchema;
        }

        /**
         * @return tableName
         */
        public String getTableName() {
            return this.tableName;
        }

        /**
         * @return tableSchema
         */
        public TableSchema getTableSchema() {
            return this.tableSchema;
        }

        public static final class Builder {
            private String dataSourceId; 
            private String dataSourceName; 
            private String devSchema; 
            private String metadataStorageMode; 
            private String metadataStorageType; 
            private String prodSchema; 
            private String tableName; 
            private TableSchema tableSchema; 

            private Builder() {
            } 

            private Builder(MetadataStorageConfig model) {
                this.dataSourceId = model.dataSourceId;
                this.dataSourceName = model.dataSourceName;
                this.devSchema = model.devSchema;
                this.metadataStorageMode = model.metadataStorageMode;
                this.metadataStorageType = model.metadataStorageType;
                this.prodSchema = model.prodSchema;
                this.tableName = model.tableName;
                this.tableSchema = model.tableSchema;
            } 

            /**
             * <p>The data source ID.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>7445343860022804608</p>
             */
            public Builder dataSourceId(String dataSourceId) {
                this.dataSourceId = dataSourceId;
                return this;
            }

            /**
             * <p>The data source name.</p>
             * 
             * <strong>example:</strong>
             * <p>Test data source</p>
             */
            public Builder dataSourceName(String dataSourceName) {
                this.dataSourceName = dataSourceName;
                return this;
            }

            /**
             * <p>The development database or schema.</p>
             * 
             * <strong>example:</strong>
             * <p>HTML content extraction/test423/</p>
             */
            public Builder devSchema(String devSchema) {
                this.devSchema = devSchema;
                return this;
            }

            /**
             * <p>The storage destination, such as a new table or an existing table.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>CREATE</p>
             */
            public Builder metadataStorageMode(String metadataStorageMode) {
                this.metadataStorageMode = metadataStorageMode;
                return this;
            }

            /**
             * <p>The metastore type.</p>
             * 
             * <strong>example:</strong>
             * <p>MILVUS</p>
             */
            public Builder metadataStorageType(String metadataStorageType) {
                this.metadataStorageType = metadataStorageType;
                return this;
            }

            /**
             * <p>The production database or schema.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>HTML content extraction/test423/</p>
             */
            public Builder prodSchema(String prodSchema) {
                this.prodSchema = prodSchema;
                return this;
            }

            /**
             * <p>The table name.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>s_crm_all_plt_jala_shop</p>
             */
            public Builder tableName(String tableName) {
                this.tableName = tableName;
                return this;
            }

            /**
             * <p>The table schema configuration.</p>
             */
            public Builder tableSchema(TableSchema tableSchema) {
                this.tableSchema = tableSchema;
                return this;
            }

            public MetadataStorageConfig build() {
                return new MetadataStorageConfig(this);
            } 

        } 

    }
    /**
     * 
     * {@link ListDatasetsResponseBody} extends {@link TeaModel}
     *
     * <p>ListDatasetsResponseBody</p>
     */
    public static class ColumnsVectorIndexConfig extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Dimension")
        @com.aliyun.core.annotation.Validation(required = true)
        private Long dimension;

        @com.aliyun.core.annotation.NameInMap("EmbeddingModel")
        @com.aliyun.core.annotation.Validation(required = true)
        private String embeddingModel;

        @com.aliyun.core.annotation.NameInMap("IndexParams")
        private java.util.Map<String, ?> indexParams;

        @com.aliyun.core.annotation.NameInMap("IndexType")
        @com.aliyun.core.annotation.Validation(required = true)
        private String indexType;

        @com.aliyun.core.annotation.NameInMap("SimilarityType")
        @com.aliyun.core.annotation.Validation(required = true)
        private String similarityType;

        private ColumnsVectorIndexConfig(Builder builder) {
            this.dimension = builder.dimension;
            this.embeddingModel = builder.embeddingModel;
            this.indexParams = builder.indexParams;
            this.indexType = builder.indexType;
            this.similarityType = builder.similarityType;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static ColumnsVectorIndexConfig create() {
            return builder().build();
        }

        /**
         * @return dimension
         */
        public Long getDimension() {
            return this.dimension;
        }

        /**
         * @return embeddingModel
         */
        public String getEmbeddingModel() {
            return this.embeddingModel;
        }

        /**
         * @return indexParams
         */
        public java.util.Map<String, ?> getIndexParams() {
            return this.indexParams;
        }

        /**
         * @return indexType
         */
        public String getIndexType() {
            return this.indexType;
        }

        /**
         * @return similarityType
         */
        public String getSimilarityType() {
            return this.similarityType;
        }

        public static final class Builder {
            private Long dimension; 
            private String embeddingModel; 
            private java.util.Map<String, ?> indexParams; 
            private String indexType; 
            private String similarityType; 

            private Builder() {
            } 

            private Builder(ColumnsVectorIndexConfig model) {
                this.dimension = model.dimension;
                this.embeddingModel = model.embeddingModel;
                this.indexParams = model.indexParams;
                this.indexType = model.indexType;
                this.similarityType = model.similarityType;
            } 

            /**
             * <p>The vector dimension.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>0</p>
             */
            public Builder dimension(Long dimension) {
                this.dimension = dimension;
                return this;
            }

            /**
             * <p>The embedding model.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>multimodal-embedding-v1</p>
             */
            public Builder embeddingModel(String embeddingModel) {
                this.embeddingModel = embeddingModel;
                return this;
            }

            /**
             * <p>The index build parameters.</p>
             * 
             * <strong>example:</strong>
             * <p>{&quot;test&quot;:&quot;test&quot;,&quot;test2&quot;:1}</p>
             */
            public Builder indexParams(java.util.Map<String, ?> indexParams) {
                this.indexParams = indexParams;
                return this;
            }

            /**
             * <p>The index type. PostgreSQL supports IVFFlat and HNSW. Milvus supports all index types.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>AUTOINDEX</p>
             */
            public Builder indexType(String indexType) {
                this.indexType = indexType;
                return this;
            }

            /**
             * <p>The similarity type. Valid values: COSINE, L2, and IP. Default value: COSINE.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>COSINE</p>
             */
            public Builder similarityType(String similarityType) {
                this.similarityType = similarityType;
                return this;
            }

            public ColumnsVectorIndexConfig build() {
                return new ColumnsVectorIndexConfig(this);
            } 

        } 

    }
    /**
     * 
     * {@link ListDatasetsResponseBody} extends {@link TeaModel}
     *
     * <p>ListDatasetsResponseBody</p>
     */
    public static class TableSchemaColumns extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Comment")
        private String comment;

        @com.aliyun.core.annotation.NameInMap("ElementType")
        private String elementType;

        @com.aliyun.core.annotation.NameInMap("MaxCapacity")
        private Integer maxCapacity;

        @com.aliyun.core.annotation.NameInMap("Name")
        @com.aliyun.core.annotation.Validation(required = true)
        private String name;

        @com.aliyun.core.annotation.NameInMap("Pk")
        @com.aliyun.core.annotation.Validation(required = true)
        private Boolean pk;

        @com.aliyun.core.annotation.NameInMap("Type")
        @com.aliyun.core.annotation.Validation(required = true)
        private String type;

        @com.aliyun.core.annotation.NameInMap("Url")
        private Boolean url;

        @com.aliyun.core.annotation.NameInMap("VectorIndexConfig")
        private ColumnsVectorIndexConfig vectorIndexConfig;

        private TableSchemaColumns(Builder builder) {
            this.comment = builder.comment;
            this.elementType = builder.elementType;
            this.maxCapacity = builder.maxCapacity;
            this.name = builder.name;
            this.pk = builder.pk;
            this.type = builder.type;
            this.url = builder.url;
            this.vectorIndexConfig = builder.vectorIndexConfig;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static TableSchemaColumns create() {
            return builder().build();
        }

        /**
         * @return comment
         */
        public String getComment() {
            return this.comment;
        }

        /**
         * @return elementType
         */
        public String getElementType() {
            return this.elementType;
        }

        /**
         * @return maxCapacity
         */
        public Integer getMaxCapacity() {
            return this.maxCapacity;
        }

        /**
         * @return name
         */
        public String getName() {
            return this.name;
        }

        /**
         * @return pk
         */
        public Boolean getPk() {
            return this.pk;
        }

        /**
         * @return type
         */
        public String getType() {
            return this.type;
        }

        /**
         * @return url
         */
        public Boolean getUrl() {
            return this.url;
        }

        /**
         * @return vectorIndexConfig
         */
        public ColumnsVectorIndexConfig getVectorIndexConfig() {
            return this.vectorIndexConfig;
        }

        public static final class Builder {
            private String comment; 
            private String elementType; 
            private Integer maxCapacity; 
            private String name; 
            private Boolean pk; 
            private String type; 
            private Boolean url; 
            private ColumnsVectorIndexConfig vectorIndexConfig; 

            private Builder() {
            } 

            private Builder(TableSchemaColumns model) {
                this.comment = model.comment;
                this.elementType = model.elementType;
                this.maxCapacity = model.maxCapacity;
                this.name = model.name;
                this.pk = model.pk;
                this.type = model.type;
                this.url = model.url;
                this.vectorIndexConfig = model.vectorIndexConfig;
            } 

            /**
             * <p><strong>The field description.</strong></p>
             * 
             * <strong>example:</strong>
             * <p>Entry time</p>
             */
            public Builder comment(String comment) {
                this.comment = comment;
                return this;
            }

            /**
             * <p><strong>The subtype of the array element. This parameter is valid only when the type is ARRAY.</strong></p>
             * 
             * <strong>example:</strong>
             * <p>INT64</p>
             */
            public Builder elementType(String elementType) {
                this.elementType = elementType;
                return this;
            }

            /**
             * <p><strong>The maximum capacity of the array. This parameter is valid only when the type is ARRAY. Default value: 4096.</strong></p>
             * 
             * <strong>example:</strong>
             * <p>35</p>
             */
            public Builder maxCapacity(Integer maxCapacity) {
                this.maxCapacity = maxCapacity;
                return this;
            }

            /**
             * <p><strong>The column name.</strong></p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>happen_time</p>
             */
            public Builder name(String name) {
                this.name = name;
                return this;
            }

            /**
             * <p>Specifies whether the column is a primary key.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>false</p>
             */
            public Builder pk(Boolean pk) {
                this.pk = pk;
                return this;
            }

            /**
             * <p><strong>The column type.</strong></p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>date</p>
             */
            public Builder type(String type) {
                this.type = type;
                return this;
            }

            /**
             * <p>Specifies whether the column is a URL.</p>
             * 
             * <strong>example:</strong>
             * <p>false</p>
             */
            public Builder url(Boolean url) {
                this.url = url;
                return this;
            }

            /**
             * <p>The vector index configuration.</p>
             */
            public Builder vectorIndexConfig(ColumnsVectorIndexConfig vectorIndexConfig) {
                this.vectorIndexConfig = vectorIndexConfig;
                return this;
            }

            public TableSchemaColumns build() {
                return new TableSchemaColumns(this);
            } 

        } 

    }
    /**
     * 
     * {@link ListDatasetsResponseBody} extends {@link TeaModel}
     *
     * <p>ListDatasetsResponseBody</p>
     */
    public static class RealtimeMetaTableConfigTableSchema extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Columns")
        private java.util.List<TableSchemaColumns> columns;

        private RealtimeMetaTableConfigTableSchema(Builder builder) {
            this.columns = builder.columns;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static RealtimeMetaTableConfigTableSchema create() {
            return builder().build();
        }

        /**
         * @return columns
         */
        public java.util.List<TableSchemaColumns> getColumns() {
            return this.columns;
        }

        public static final class Builder {
            private java.util.List<TableSchemaColumns> columns; 

            private Builder() {
            } 

            private Builder(RealtimeMetaTableConfigTableSchema model) {
                this.columns = model.columns;
            } 

            /**
             * <p>The list of columns.</p>
             */
            public Builder columns(java.util.List<TableSchemaColumns> columns) {
                this.columns = columns;
                return this;
            }

            public RealtimeMetaTableConfigTableSchema build() {
                return new RealtimeMetaTableConfigTableSchema(this);
            } 

        } 

    }
    /**
     * 
     * {@link ListDatasetsResponseBody} extends {@link TeaModel}
     *
     * <p>ListDatasetsResponseBody</p>
     */
    public static class RealtimeMetaTableConfig extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("DatasourceType")
        @com.aliyun.core.annotation.Validation(required = true)
        private String datasourceType;

        @com.aliyun.core.annotation.NameInMap("MetaTableName")
        @com.aliyun.core.annotation.Validation(required = true)
        private String metaTableName;

        @com.aliyun.core.annotation.NameInMap("ProjectId")
        @com.aliyun.core.annotation.Validation(required = true)
        private Long projectId;

        @com.aliyun.core.annotation.NameInMap("TableSchema")
        private RealtimeMetaTableConfigTableSchema tableSchema;

        private RealtimeMetaTableConfig(Builder builder) {
            this.datasourceType = builder.datasourceType;
            this.metaTableName = builder.metaTableName;
            this.projectId = builder.projectId;
            this.tableSchema = builder.tableSchema;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static RealtimeMetaTableConfig create() {
            return builder().build();
        }

        /**
         * @return datasourceType
         */
        public String getDatasourceType() {
            return this.datasourceType;
        }

        /**
         * @return metaTableName
         */
        public String getMetaTableName() {
            return this.metaTableName;
        }

        /**
         * @return projectId
         */
        public Long getProjectId() {
            return this.projectId;
        }

        /**
         * @return tableSchema
         */
        public RealtimeMetaTableConfigTableSchema getTableSchema() {
            return this.tableSchema;
        }

        public static final class Builder {
            private String datasourceType; 
            private String metaTableName; 
            private Long projectId; 
            private RealtimeMetaTableConfigTableSchema tableSchema; 

            private Builder() {
            } 

            private Builder(RealtimeMetaTableConfig model) {
                this.datasourceType = model.datasourceType;
                this.metaTableName = model.metaTableName;
                this.projectId = model.projectId;
                this.tableSchema = model.tableSchema;
            } 

            /**
             * <p>The data source type of the metatable. Only KAFKA is supported in the current phase.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>KAFKA</p>
             */
            public Builder datasourceType(String datasourceType) {
                this.datasourceType = datasourceType;
                return this;
            }

            /**
             * <p>The metatable name.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>Test metatable</p>
             */
            public Builder metaTableName(String metaTableName) {
                this.metaTableName = metaTableName;
                return this;
            }

            /**
             * <p>The ID of the project to which the metatable belongs. Cross-project access is supported.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>7128268454335680</p>
             */
            public Builder projectId(Long projectId) {
                this.projectId = projectId;
                return this;
            }

            /**
             * <p>The table schema configuration. This configuration reuses <code>MetadataStorageConfigDTO.TableSchemaDTO</code>.</p>
             */
            public Builder tableSchema(RealtimeMetaTableConfigTableSchema tableSchema) {
                this.tableSchema = tableSchema;
                return this;
            }

            public RealtimeMetaTableConfig build() {
                return new RealtimeMetaTableConfig(this);
            } 

        } 

    }
    /**
     * 
     * {@link ListDatasetsResponseBody} extends {@link TeaModel}
     *
     * <p>ListDatasetsResponseBody</p>
     */
    public static class DataVersionConfig extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("FileStorageConfig")
        private FileStorageConfig fileStorageConfig;

        @com.aliyun.core.annotation.NameInMap("MetadataStorageConfig")
        private MetadataStorageConfig metadataStorageConfig;

        @com.aliyun.core.annotation.NameInMap("RealtimeMetaTableConfig")
        private RealtimeMetaTableConfig realtimeMetaTableConfig;

        @com.aliyun.core.annotation.NameInMap("VersionDescription")
        private String versionDescription;

        private DataVersionConfig(Builder builder) {
            this.fileStorageConfig = builder.fileStorageConfig;
            this.metadataStorageConfig = builder.metadataStorageConfig;
            this.realtimeMetaTableConfig = builder.realtimeMetaTableConfig;
            this.versionDescription = builder.versionDescription;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static DataVersionConfig create() {
            return builder().build();
        }

        /**
         * @return fileStorageConfig
         */
        public FileStorageConfig getFileStorageConfig() {
            return this.fileStorageConfig;
        }

        /**
         * @return metadataStorageConfig
         */
        public MetadataStorageConfig getMetadataStorageConfig() {
            return this.metadataStorageConfig;
        }

        /**
         * @return realtimeMetaTableConfig
         */
        public RealtimeMetaTableConfig getRealtimeMetaTableConfig() {
            return this.realtimeMetaTableConfig;
        }

        /**
         * @return versionDescription
         */
        public String getVersionDescription() {
            return this.versionDescription;
        }

        public static final class Builder {
            private FileStorageConfig fileStorageConfig; 
            private MetadataStorageConfig metadataStorageConfig; 
            private RealtimeMetaTableConfig realtimeMetaTableConfig; 
            private String versionDescription; 

            private Builder() {
            } 

            private Builder(DataVersionConfig model) {
                this.fileStorageConfig = model.fileStorageConfig;
                this.metadataStorageConfig = model.metadataStorageConfig;
                this.realtimeMetaTableConfig = model.realtimeMetaTableConfig;
                this.versionDescription = model.versionDescription;
            } 

            /**
             * <p>The file storage configuration.</p>
             */
            public Builder fileStorageConfig(FileStorageConfig fileStorageConfig) {
                this.fileStorageConfig = fileStorageConfig;
                return this;
            }

            /**
             * <p>The metastore configuration.</p>
             */
            public Builder metadataStorageConfig(MetadataStorageConfig metadataStorageConfig) {
                this.metadataStorageConfig = metadataStorageConfig;
                return this;
            }

            /**
             * <p>The real-time metatable configuration. This configuration takes effect only when <code>metadataStorageType</code> is set to <code>REALTIME_META_TABLE</code>.</p>
             */
            public Builder realtimeMetaTableConfig(RealtimeMetaTableConfig realtimeMetaTableConfig) {
                this.realtimeMetaTableConfig = realtimeMetaTableConfig;
                return this;
            }

            /**
             * <p>The version description.</p>
             * 
             * <strong>example:</strong>
             * <p>Test dataset version</p>
             */
            public Builder versionDescription(String versionDescription) {
                this.versionDescription = versionDescription;
                return this;
            }

            public DataVersionConfig build() {
                return new DataVersionConfig(this);
            } 

        } 

    }
    /**
     * 
     * {@link ListDatasetsResponseBody} extends {@link TeaModel}
     *
     * <p>ListDatasetsResponseBody</p>
     */
    public static class VersionList extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("ApiInfo")
        private ApiInfo apiInfo;

        @com.aliyun.core.annotation.NameInMap("Creator")
        private String creator;

        @com.aliyun.core.annotation.NameInMap("DataVersionConfig")
        private DataVersionConfig dataVersionConfig;

        @com.aliyun.core.annotation.NameInMap("DatasetId")
        private Long datasetId;

        @com.aliyun.core.annotation.NameInMap("GmtCreate")
        private String gmtCreate;

        @com.aliyun.core.annotation.NameInMap("GmtModified")
        private String gmtModified;

        @com.aliyun.core.annotation.NameInMap("Id")
        private Long id;

        @com.aliyun.core.annotation.NameInMap("Version")
        private String version;

        private VersionList(Builder builder) {
            this.apiInfo = builder.apiInfo;
            this.creator = builder.creator;
            this.dataVersionConfig = builder.dataVersionConfig;
            this.datasetId = builder.datasetId;
            this.gmtCreate = builder.gmtCreate;
            this.gmtModified = builder.gmtModified;
            this.id = builder.id;
            this.version = builder.version;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static VersionList create() {
            return builder().build();
        }

        /**
         * @return apiInfo
         */
        public ApiInfo getApiInfo() {
            return this.apiInfo;
        }

        /**
         * @return creator
         */
        public String getCreator() {
            return this.creator;
        }

        /**
         * @return dataVersionConfig
         */
        public DataVersionConfig getDataVersionConfig() {
            return this.dataVersionConfig;
        }

        /**
         * @return datasetId
         */
        public Long getDatasetId() {
            return this.datasetId;
        }

        /**
         * @return gmtCreate
         */
        public String getGmtCreate() {
            return this.gmtCreate;
        }

        /**
         * @return gmtModified
         */
        public String getGmtModified() {
            return this.gmtModified;
        }

        /**
         * @return id
         */
        public Long getId() {
            return this.id;
        }

        /**
         * @return version
         */
        public String getVersion() {
            return this.version;
        }

        public static final class Builder {
            private ApiInfo apiInfo; 
            private String creator; 
            private DataVersionConfig dataVersionConfig; 
            private Long datasetId; 
            private String gmtCreate; 
            private String gmtModified; 
            private Long id; 
            private String version; 

            private Builder() {
            } 

            private Builder(VersionList model) {
                this.apiInfo = model.apiInfo;
                this.creator = model.creator;
                this.dataVersionConfig = model.dataVersionConfig;
                this.datasetId = model.datasetId;
                this.gmtCreate = model.gmtCreate;
                this.gmtModified = model.gmtModified;
                this.id = model.id;
                this.version = model.version;
            } 

            /**
             * <p>The API information of the online dataset.</p>
             */
            public Builder apiInfo(ApiInfo apiInfo) {
                this.apiInfo = apiInfo;
                return this;
            }

            /**
             * <p>The ID of the creator.</p>
             * 
             * <strong>example:</strong>
             * <p>300001391</p>
             */
            public Builder creator(String creator) {
                this.creator = creator;
                return this;
            }

            /**
             * <p>The dataset version configuration.</p>
             */
            public Builder dataVersionConfig(DataVersionConfig dataVersionConfig) {
                this.dataVersionConfig = dataVersionConfig;
                return this;
            }

            /**
             * <p>The dataset ID.</p>
             * 
             * <strong>example:</strong>
             * <p>7280832407583104</p>
             */
            public Builder datasetId(Long datasetId) {
                this.datasetId = datasetId;
                return this;
            }

            /**
             * <p>The creation time.</p>
             * 
             * <strong>example:</strong>
             * <p>2026-04-28 10:03:49</p>
             */
            public Builder gmtCreate(String gmtCreate) {
                this.gmtCreate = gmtCreate;
                return this;
            }

            /**
             * <p>The modification time.</p>
             * 
             * <strong>example:</strong>
             * <p>1749450490000</p>
             */
            public Builder gmtModified(String gmtModified) {
                this.gmtModified = gmtModified;
                return this;
            }

            /**
             * <p>The version ID.</p>
             * 
             * <strong>example:</strong>
             * <p>7280840713415040</p>
             */
            public Builder id(Long id) {
                this.id = id;
                return this;
            }

            /**
             * <p>The version number.</p>
             * 
             * <strong>example:</strong>
             * <p>V4</p>
             */
            public Builder version(String version) {
                this.version = version;
                return this;
            }

            public VersionList build() {
                return new VersionList(this);
            } 

        } 

    }
    /**
     * 
     * {@link ListDatasetsResponseBody} extends {@link TeaModel}
     *
     * <p>ListDatasetsResponseBody</p>
     */
    public static class ResultData extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("ContentType")
        private String contentType;

        @com.aliyun.core.annotation.NameInMap("Creator")
        private String creator;

        @com.aliyun.core.annotation.NameInMap("CreatorName")
        private String creatorName;

        @com.aliyun.core.annotation.NameInMap("DataCellId")
        private String dataCellId;

        @com.aliyun.core.annotation.NameInMap("DataCellName")
        private String dataCellName;

        @com.aliyun.core.annotation.NameInMap("Description")
        private String description;

        @com.aliyun.core.annotation.NameInMap("Directory")
        private String directory;

        @com.aliyun.core.annotation.NameInMap("FileId")
        private Long fileId;

        @com.aliyun.core.annotation.NameInMap("GmtCreate")
        private String gmtCreate;

        @com.aliyun.core.annotation.NameInMap("GmtModified")
        private String gmtModified;

        @com.aliyun.core.annotation.NameInMap("Id")
        private Long id;

        @com.aliyun.core.annotation.NameInMap("LockOwner")
        private String lockOwner;

        @com.aliyun.core.annotation.NameInMap("LockOwnerName")
        private String lockOwnerName;

        @com.aliyun.core.annotation.NameInMap("MetadataStorageType")
        private String metadataStorageType;

        @com.aliyun.core.annotation.NameInMap("Name")
        private String name;

        @com.aliyun.core.annotation.NameInMap("OwnerList")
        private java.util.List<OwnerList> ownerList;

        @com.aliyun.core.annotation.NameInMap("ProjectId")
        private Long projectId;

        @com.aliyun.core.annotation.NameInMap("ProjectName")
        private String projectName;

        @com.aliyun.core.annotation.NameInMap("Scenario")
        private String scenario;

        @com.aliyun.core.annotation.NameInMap("StorageType")
        private String storageType;

        @com.aliyun.core.annotation.NameInMap("TenantId")
        private Long tenantId;

        @com.aliyun.core.annotation.NameInMap("Type")
        private String type;

        @com.aliyun.core.annotation.NameInMap("VersionList")
        private java.util.List<VersionList> versionList;

        private ResultData(Builder builder) {
            this.contentType = builder.contentType;
            this.creator = builder.creator;
            this.creatorName = builder.creatorName;
            this.dataCellId = builder.dataCellId;
            this.dataCellName = builder.dataCellName;
            this.description = builder.description;
            this.directory = builder.directory;
            this.fileId = builder.fileId;
            this.gmtCreate = builder.gmtCreate;
            this.gmtModified = builder.gmtModified;
            this.id = builder.id;
            this.lockOwner = builder.lockOwner;
            this.lockOwnerName = builder.lockOwnerName;
            this.metadataStorageType = builder.metadataStorageType;
            this.name = builder.name;
            this.ownerList = builder.ownerList;
            this.projectId = builder.projectId;
            this.projectName = builder.projectName;
            this.scenario = builder.scenario;
            this.storageType = builder.storageType;
            this.tenantId = builder.tenantId;
            this.type = builder.type;
            this.versionList = builder.versionList;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static ResultData create() {
            return builder().build();
        }

        /**
         * @return contentType
         */
        public String getContentType() {
            return this.contentType;
        }

        /**
         * @return creator
         */
        public String getCreator() {
            return this.creator;
        }

        /**
         * @return creatorName
         */
        public String getCreatorName() {
            return this.creatorName;
        }

        /**
         * @return dataCellId
         */
        public String getDataCellId() {
            return this.dataCellId;
        }

        /**
         * @return dataCellName
         */
        public String getDataCellName() {
            return this.dataCellName;
        }

        /**
         * @return description
         */
        public String getDescription() {
            return this.description;
        }

        /**
         * @return directory
         */
        public String getDirectory() {
            return this.directory;
        }

        /**
         * @return fileId
         */
        public Long getFileId() {
            return this.fileId;
        }

        /**
         * @return gmtCreate
         */
        public String getGmtCreate() {
            return this.gmtCreate;
        }

        /**
         * @return gmtModified
         */
        public String getGmtModified() {
            return this.gmtModified;
        }

        /**
         * @return id
         */
        public Long getId() {
            return this.id;
        }

        /**
         * @return lockOwner
         */
        public String getLockOwner() {
            return this.lockOwner;
        }

        /**
         * @return lockOwnerName
         */
        public String getLockOwnerName() {
            return this.lockOwnerName;
        }

        /**
         * @return metadataStorageType
         */
        public String getMetadataStorageType() {
            return this.metadataStorageType;
        }

        /**
         * @return name
         */
        public String getName() {
            return this.name;
        }

        /**
         * @return ownerList
         */
        public java.util.List<OwnerList> getOwnerList() {
            return this.ownerList;
        }

        /**
         * @return projectId
         */
        public Long getProjectId() {
            return this.projectId;
        }

        /**
         * @return projectName
         */
        public String getProjectName() {
            return this.projectName;
        }

        /**
         * @return scenario
         */
        public String getScenario() {
            return this.scenario;
        }

        /**
         * @return storageType
         */
        public String getStorageType() {
            return this.storageType;
        }

        /**
         * @return tenantId
         */
        public Long getTenantId() {
            return this.tenantId;
        }

        /**
         * @return type
         */
        public String getType() {
            return this.type;
        }

        /**
         * @return versionList
         */
        public java.util.List<VersionList> getVersionList() {
            return this.versionList;
        }

        public static final class Builder {
            private String contentType; 
            private String creator; 
            private String creatorName; 
            private String dataCellId; 
            private String dataCellName; 
            private String description; 
            private String directory; 
            private Long fileId; 
            private String gmtCreate; 
            private String gmtModified; 
            private Long id; 
            private String lockOwner; 
            private String lockOwnerName; 
            private String metadataStorageType; 
            private String name; 
            private java.util.List<OwnerList> ownerList; 
            private Long projectId; 
            private String projectName; 
            private String scenario; 
            private String storageType; 
            private Long tenantId; 
            private String type; 
            private java.util.List<VersionList> versionList; 

            private Builder() {
            } 

            private Builder(ResultData model) {
                this.contentType = model.contentType;
                this.creator = model.creator;
                this.creatorName = model.creatorName;
                this.dataCellId = model.dataCellId;
                this.dataCellName = model.dataCellName;
                this.description = model.description;
                this.directory = model.directory;
                this.fileId = model.fileId;
                this.gmtCreate = model.gmtCreate;
                this.gmtModified = model.gmtModified;
                this.id = model.id;
                this.lockOwner = model.lockOwner;
                this.lockOwnerName = model.lockOwnerName;
                this.metadataStorageType = model.metadataStorageType;
                this.name = model.name;
                this.ownerList = model.ownerList;
                this.projectId = model.projectId;
                this.projectName = model.projectName;
                this.scenario = model.scenario;
                this.storageType = model.storageType;
                this.tenantId = model.tenantId;
                this.type = model.type;
                this.versionList = model.versionList;
            } 

            /**
             * <p>The content type.</p>
             * 
             * <strong>example:</strong>
             * <p>GENERAL</p>
             */
            public Builder contentType(String contentType) {
                this.contentType = contentType;
                return this;
            }

            /**
             * <p>The ID of the creator.</p>
             * 
             * <strong>example:</strong>
             * <p>300001391</p>
             */
            public Builder creator(String creator) {
                this.creator = creator;
                return this;
            }

            /**
             * <p>The name of the creator.</p>
             * 
             * <strong>example:</strong>
             * <p>Zhang San</p>
             */
            public Builder creatorName(String creatorName) {
                this.creatorName = creatorName;
                return this;
            }

            /**
             * <p>The data domain ID.</p>
             * 
             * <strong>example:</strong>
             * <p>74280</p>
             */
            public Builder dataCellId(String dataCellId) {
                this.dataCellId = dataCellId;
                return this;
            }

            /**
             * <p><strong>The data domain name.</strong></p>
             * 
             * <strong>example:</strong>
             * <p>Offline data domain</p>
             */
            public Builder dataCellName(String dataCellName) {
                this.dataCellName = dataCellName;
                return this;
            }

            /**
             * <p>The description.</p>
             * 
             * <strong>example:</strong>
             * <p>Test dataset</p>
             */
            public Builder description(String description) {
                this.description = description;
                return this;
            }

            /**
             * <p>The directory, which is obtained from the file service by using the file ID.</p>
             * 
             * <strong>example:</strong>
             * <p>/</p>
             */
            public Builder directory(String directory) {
                this.directory = directory;
                return this;
            }

            /**
             * <p>The file ID.</p>
             * 
             * <strong>example:</strong>
             * <p>7285340579984832</p>
             */
            public Builder fileId(Long fileId) {
                this.fileId = fileId;
                return this;
            }

            /**
             * <p>The creation time.</p>
             * 
             * <strong>example:</strong>
             * <p>2026-05-18 17:07:54.237771</p>
             */
            public Builder gmtCreate(String gmtCreate) {
                this.gmtCreate = gmtCreate;
                return this;
            }

            /**
             * <p>The modification time.</p>
             * 
             * <strong>example:</strong>
             * <p>2026-05-18 17:07:54.237771</p>
             */
            public Builder gmtModified(String gmtModified) {
                this.gmtModified = gmtModified;
                return this;
            }

            /**
             * <p>The dataset ID, which is the business primary key.</p>
             * 
             * <strong>example:</strong>
             * <p>7128268454335680</p>
             */
            public Builder id(Long id) {
                this.id = id;
                return this;
            }

            /**
             * <p>The ID of the development owner.</p>
             * 
             * <strong>example:</strong>
             * <p>300001391</p>
             */
            public Builder lockOwner(String lockOwner) {
                this.lockOwner = lockOwner;
                return this;
            }

            /**
             * <p>The name of the development owner (Displayed Fields in the interface).</p>
             * 
             * <strong>example:</strong>
             * <p>Zhang San</p>
             */
            public Builder lockOwnerName(String lockOwnerName) {
                this.lockOwnerName = lockOwnerName;
                return this;
            }

            /**
             * <p><strong>The metastore type.</strong></p>
             * 
             * <strong>example:</strong>
             * <p>POSTGRESQL</p>
             */
            public Builder metadataStorageType(String metadataStorageType) {
                this.metadataStorageType = metadataStorageType;
                return this;
            }

            /**
             * <p>The dataset name.</p>
             * 
             * <strong>example:</strong>
             * <p>audio_dataset</p>
             */
            public Builder name(String name) {
                this.name = name;
                return this;
            }

            /**
             * <p>The list of owners.</p>
             */
            public Builder ownerList(java.util.List<OwnerList> ownerList) {
                this.ownerList = ownerList;
                return this;
            }

            /**
             * <p>The ID of the project to which the dataset belongs.</p>
             * 
             * <strong>example:</strong>
             * <p>7290731813137728</p>
             */
            public Builder projectId(Long projectId) {
                this.projectId = projectId;
                return this;
            }

            /**
             * <p>The name of the project to which the dataset belongs.</p>
             * 
             * <strong>example:</strong>
             * <p>ds_tm</p>
             */
            public Builder projectName(String projectName) {
                this.projectName = projectName;
                return this;
            }

            /**
             * <p>The dataset scenarios. Valid values: OFFLINE (offline, default) and REALTIME (real-time).</p>
             * 
             * <strong>example:</strong>
             * <p>OFFLINE</p>
             */
            public Builder scenario(String scenario) {
                this.scenario = scenario;
                return this;
            }

            /**
             * <p><strong>The storage type.</strong></p>
             * 
             * <strong>example:</strong>
             * <p>OSS</p>
             */
            public Builder storageType(String storageType) {
                this.storageType = storageType;
                return this;
            }

            /**
             * <p>The tenant ID.</p>
             * 
             * <strong>example:</strong>
             * <p>300001413</p>
             */
            public Builder tenantId(Long tenantId) {
                this.tenantId = tenantId;
                return this;
            }

            /**
             * <p><strong>The dataset type.</strong></p>
             * 
             * <strong>example:</strong>
             * <p>HYBRID</p>
             */
            public Builder type(String type) {
                this.type = type;
                return this;
            }

            /**
             * <p>The list of versions.</p>
             */
            public Builder versionList(java.util.List<VersionList> versionList) {
                this.versionList = versionList;
                return this;
            }

            public ResultData build() {
                return new ResultData(this);
            } 

        } 

    }
    /**
     * 
     * {@link ListDatasetsResponseBody} extends {@link TeaModel}
     *
     * <p>ListDatasetsResponseBody</p>
     */
    public static class PageResult extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Count")
        private Integer count;

        @com.aliyun.core.annotation.NameInMap("ResultData")
        private java.util.List<ResultData> resultData;

        private PageResult(Builder builder) {
            this.count = builder.count;
            this.resultData = builder.resultData;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static PageResult create() {
            return builder().build();
        }

        /**
         * @return count
         */
        public Integer getCount() {
            return this.count;
        }

        /**
         * @return resultData
         */
        public java.util.List<ResultData> getResultData() {
            return this.resultData;
        }

        public static final class Builder {
            private Integer count; 
            private java.util.List<ResultData> resultData; 

            private Builder() {
            } 

            private Builder(PageResult model) {
                this.count = model.count;
                this.resultData = model.resultData;
            } 

            /**
             * <p>The actual total count.</p>
             * 
             * <strong>example:</strong>
             * <p>12</p>
             */
            public Builder count(Integer count) {
                this.count = count;
                return this;
            }

            /**
             * <p>The object.</p>
             */
            public Builder resultData(java.util.List<ResultData> resultData) {
                this.resultData = resultData;
                return this;
            }

            public PageResult build() {
                return new PageResult(this);
            } 

        } 

    }
}
